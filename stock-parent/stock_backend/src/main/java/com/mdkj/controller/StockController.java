package com.mdkj.controller;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import com.mdkj.domain.StockBlock;
import com.mdkj.domain.UpStockUpDownDomain;
import com.mdkj.service.StockService;
import com.mdkj.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/quot")
public class StockController {

    @Autowired
    private StockService stockService;

    @GetMapping("/index/all")
    public R<?> getInnerMarketInfo() {
        return R.ok(stockService.getInnerMarketInfo());
    }

    /**
     * 获取股票涨跌信息
     * @param pageNum
     * @param pageSize
     * @return
     */
    @GetMapping("/stock/all")
    public R<?> getStockInfoByPage(@RequestParam(name = "page", defaultValue = "1", required = false) Integer pageNum,
                                   @RequestParam(name = "pageSize", defaultValue = "20", required = false) Integer pageSize) {
        return stockService.getStockInfoByPage(pageNum, pageSize); // 获取股票涨跌信息
    }

    /**
     * 统计最新股票交易日内每分钟的涨跌停的股票数量
     * @return
     */
    @GetMapping("/updown/count")
    public R<?> getStockUpdownCount() {
        return stockService.getStockUpdownCount(); // 统计最新股票交易日内每分钟的涨跌停的股票数量
    }

    @GetMapping("/stock/increase")
    public R<List<UpStockUpDownDomain>> getStockIncrease() {
        return stockService.getStockIncreaseList();


    }

    @GetMapping("/stock/tradeAmt")
    public R<?> getStockTradeAmt() {
        return stockService.getComparedStockTradeAmt(); // 功能描述：统计国内A股大盘T日和T-1日成交量对比功能（
    }

    /**
     * 统计最新交易时间点下股票(A股) 在各个涨幅区间的数量
     * @return
     */
    @GetMapping("/stock/updown")
    public R<Map> getIncreaseRangeInfo() {
        return stockService.getIncreaseRangeInfo(); // 统计最新交易时间点下股票(A股) 在各个涨幅区间的数量
    }
    //作业下面
    @GetMapping("/stock/block")
    public Map<String, Object> getAllStockBlocks() {
        List<StockBlock> list = stockService.getLatestStockBlockList(10);
        Map<String, Object> response = new HashMap<>();
        response.put("code", 1);
        response.put("data", list);
        return response;
    }
    //作业上面

    @GetMapping("/stock/increase/export")
    public void exportStockIncrease(HttpServletResponse response) throws IOException {
        // 设置响应头
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setCharacterEncoding("utf-8");
        String fileName = URLEncoder.encode("股票涨幅数据", "UTF-8").replaceAll("\\+", "%20");
        response.setHeader("Content-disposition", "attachment;filename*=utf-8''" + fileName + ".xlsx");

        // 获取数据
        List<UpStockUpDownDomain> dataList = stockService.getStockIncreaseList().getData();

        // 导出
        EasyExcel.write(response.getOutputStream(), UpStockUpDownDomain.class)
                .sheet("股票涨幅数据")
                .doWrite(dataList);
    }

    @PostMapping("/stock/increase/import")
    public R<?> importStockIncrease(@RequestParam("file") MultipartFile file) throws IOException {
        // 读取Excel并处理
        EasyExcel.read(file.getInputStream(), UpStockUpDownDomain.class, new AnalysisEventListener<UpStockUpDownDomain>() {
            // 批处理阈值
            private static final int BATCH_COUNT = 100;
            private List<UpStockUpDownDomain> batchList = new ArrayList<>(BATCH_COUNT);

            @Override
            public void invoke(UpStockUpDownDomain data, AnalysisContext context) {
                batchList.add(data);
                // 达到阈值时批量处理
                if (batchList.size() >= BATCH_COUNT) {
                    stockService.batchSaveStockIncrease(batchList);
                    batchList.clear();
                }
            }

            @Override
            public void doAfterAllAnalysed(AnalysisContext context) {
                // 处理剩余数据
                if (!batchList.isEmpty()) {
                    stockService.batchSaveStockIncrease(batchList);
                }
            }
        }).sheet().doRead();

        return R.ok("股票涨幅数据导入成功");
    }

}