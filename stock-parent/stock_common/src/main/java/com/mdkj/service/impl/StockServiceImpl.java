package com.mdkj.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.mdkj.domain.*;
import com.mdkj.mapper.StockMapper;
import com.mdkj.service.StockService;
import com.mdkj.utils.DateTimeUtil;
import com.mdkj.utils.PageResult;
import com.mdkj.utils.R;
import org.joda.time.DateTime;
import org.joda.time.format.DateTimeFormat;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class StockServiceImpl implements StockService {
    @Autowired
    private StockInfoConfig stockInfoConfig;

    @Autowired
    private StockMapper mapper;

    @Autowired
    private StockMapper increaseMapper;

    @Override // 获取内盘信息
    public List<InnerMarketDomain> getInnerMarketInfo() {
        Date curDate = DateTimeUtil.getLastDate4Stock(DateTime.now())
                .toDate(); // 获取最近的股票有效时间，精确到分钟
        curDate = DateTime.parse("2021-12-28 09:31:00",
                        DateTimeFormat.forPattern("yyyy-MM-dd HH:mm:ss"))
                .toDate();

        List<String> inner = stockInfoConfig.getInner(); // 内盘列表
        return mapper.getMarketInfo(curDate, inner); // 获取指定日期的指定大盘
    }
    @Override // 获取股票涨跌信息
    public R<PageResult<StockUpDownDomain>> getStockInfoByPage(Integer pageNum, Integer pageSize) { // 分页
        // 分页初始化
        PageHelper.startPage(pageNum, pageSize);
        // 获取数据
        List<StockUpDownDomain> stockInfo = mapper.getStockInfo(); // 股票涨跌信息
        // 封装分页结果
        PageInfo<StockUpDownDomain> pageInfo = new PageInfo<>(stockInfo); // 股票涨跌信息
        PageResult<StockUpDownDomain> pageResult = new PageResult<>(pageInfo); // 股票涨跌信息 | 分页数据组装
        return R.ok("msg:股票涨跌信息分页查询成功", pageResult);
    }
    @Override // 统计最新股票交易日内每分钟的涨跌停的股票数量
    public R<Map<String, List<?>>> getStockUpdownCount() {
        // 获取最新的交易时间点
        //DateTime curDateTime = DateTimeUtil.getLastDate4Stock(DateTime.now());
        DateTime curDateTime = DateTime.parse("2023-01-06 14:25:00",
                DateTimeFormat.forPattern("yyyy-MM-dd HH:mm:ss"));
        //获取结束日期
        Date endDate = curDateTime.toDate();
        //获取开始日期
        Date startDate = DateTimeUtil.getOpenDate(curDateTime).toDate(); // 获取指定日期的开盘日期
        //获取涨停股票数量
        List<Map> upList = mapper.getStockUpdownCount(startDate, endDate, 1);
        //获取跌停股票数量
        List<Map> downList = mapper.getStockUpdownCount(startDate, endDate, 0);
        Map<String, List<?>> map = new HashMap<>();
        map.put("upList", upList);
        map.put("downList", downList);
        return R.ok("统计最新股票交易日内每分钟的涨跌停的股票数量成功", map);
    }


    @Override
    public R<List<UpStockUpDownDomain>> getStockIncreaseList() {

        List<UpStockUpDownDomain> list = increaseMapper.getStockIncreaseList();
        return R.ok("涨幅榜查询成功", list);
    }

    @Override // 功能描述: 统计国内A股大盘T日和T-1日成交量对比功能（成交量为沪市和深市成交量之和）
    public R<Map<String, List<?>>> getComparedStockTradeAmt() {
        // 获取T日时间
        DateTime parse = DateTime.parse("2022-12-29 09:30:00",
                DateTimeFormat.forPattern("yyyy-MM-dd HH:mm:ss"));
        Date openDate = parse.toDate();
        DateTime endDate = DateTime.parse("2022-12-29 14:40:00",
                DateTimeFormat.forPattern("yyyy-MM-dd HH:mm:ss"));

        // 获取内盘
        List<String> inner = stockInfoConfig.getInner(); // 内盘列表

        // 获取T日交易数据
        List<Map> amtList = mapper.getSumAmtInfo(openDate, endDate.toDate(), inner);

        // 获取T-1日交易时间
        DateTime yesOpenDate = DateTime.parse("2022-12-28 09:30:00",
                DateTimeFormat.forPattern("yyyy-MM-dd HH:mm:ss"));
        DateTime yesEndDate = DateTime.parse("2022-12-28 14:40:00",
                DateTimeFormat.forPattern("yyyy-MM-dd HH:mm:ss"));

        // 获取T-1日交易数据
        List<Map> yesAmtList = mapper.getSumAmtInfo(yesOpenDate.toDate(), yesEndDate.toDate(), inner);

        Map<String, List<?>> map = new HashMap<>();
        map.put("amtList", amtList);
        map.put("yesAmtList", yesAmtList);
        return R.ok("统计国内A股大盘T日和T-1日成交量对比成功", map);
    }
    @Override // 统计最新交易时间点下股票(A股) 在各个涨幅区间的数量
    public R<Map> getIncreaseRangeInfo() {
        //1.获取当前最新的股票交易时间点
        DateTime curDateTime =
                DateTimeUtil.getLastDate4Stock(DateTime.now());//t日的截止时间点  // 获取最近的股票有效时间，精确到
        //mock data
        curDateTime = DateTime.parse("2023-01-06 09:55:00",
                DateTimeFormat.forPattern("yyyy-MM-dd HH:mm:ss"));

        //2.调用mapper获取数据
        List increaseRangeInfoByDate = mapper.getIncreaseRangeInfoByDate(curDateTime.toDate()); // 统计指定时
        HashMap<String,Object> map = new HashMap<>();
        map.put("time","2023-01-06 09:55:00");
        map.put("infos",increaseRangeInfoByDate);

        return R.ok(map);
    }

    @Resource
    private StockMapper stockBlockMapper;

    @Override
    public List<StockBlock> getLatestStockBlockList(Integer limit) {
        return stockBlockMapper.selectLatestStockBlockList(limit);
    }
    @Override
    @Transactional
    public void batchSaveStockIncrease(List<UpStockUpDownDomain> list) {
        // 这里根据实际业务场景实现批量插入逻辑
        // 示例：increaseMapper.batchInsert(list);
        // 注意：需要在对应的Mapper中添加批量插入方法
    }


}
