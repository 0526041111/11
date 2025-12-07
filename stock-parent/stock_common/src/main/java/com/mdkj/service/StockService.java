package com.mdkj.service;

import com.mdkj.domain.InnerMarketDomain;
import com.mdkj.domain.StockBlock;
import com.mdkj.domain.StockUpDownDomain;
import com.mdkj.domain.UpStockUpDownDomain;
import com.mdkj.utils.PageResult;
import com.mdkj.utils.R;

import java.util.List;
import java.util.Map;

public interface StockService {
    /**
     * 获取内盘信息
     * @return
     */
    List<InnerMarketDomain> getInnerMarketInfo();

    R<PageResult<StockUpDownDomain>> getStockInfoByPage(Integer pageNum,Integer pageSize);

    R<Map<String, List<?>>> getStockUpdownCount();

    R<List<UpStockUpDownDomain>> getStockIncreaseList();

    /**
     * 功能描述: 统计国内A股大盘T日和T-1日成交量对比功能（成交量为沪市和深市成交量之和）
     * @return
     */
    R<Map<String,List<?>>> getComparedStockTradeAmt();

    /**
     * 统计最新交易时间点下股票(A股) 在各个涨幅区间的数量
     * @return
     */
    R<Map> getIncreaseRangeInfo();
    List<StockBlock> getLatestStockBlockList(Integer limit);

    /**
     * 批量保存股票涨幅数据
     */
    void batchSaveStockIncrease(List<UpStockUpDownDomain> list);
}
