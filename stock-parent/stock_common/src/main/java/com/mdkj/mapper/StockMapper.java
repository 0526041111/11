package com.mdkj.mapper;


import com.mdkj.domain.InnerMarketDomain;
import com.mdkj.domain.StockBlock;
import com.mdkj.domain.UpStockUpDownDomain;
import com.mdkj.domain.StockUpDownDomain;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.Date;
import java.util.List;
import java.util.Map;

@Mapper
public interface StockMapper {
    @Select("SELECT\n" +
            "    market_code AS code,\n" +
            "    market_name AS name,\n" +
            "    open_point AS openPoint,\n" +
            "    cur_point AS curPoint,\n" +
            "    pre_close_point AS preClosePoint,\n" +
            "    trade_amount AS tradeAmt,\n" +
            "    trade_volume AS tradeVol,\n" +
            "    cur_point-pre_close_point AS upDown,\n" +
            "    (cur_point-pre_close_point)/pre_close_point AS rose,\n" +
            "    (max_point-min_point)/pre_close_point AS amplitude,\n" +
            "    cur_time AS curTime\n" +
            "FROM stock_market_index_info\n" +
            "WHERE market_code IN ('sh000001','sz399001')\n" +
            "ORDER BY cur_time DESC LIMIT 2;")
    List<InnerMarketDomain> getMarketInfo(@Param("curDate") Date curDate,
                                          @Param("marketCodes") List<String> marketCodes);
    @Select("select\n" +
            "    sri.trade_amount as tradeAmt,\n" +
            "    sri.pre_close_price as preClosePrice,\n" +
            "    (sri.max_price- sri.min_price)/sri.pre_close_price as amplitude,\n" +
            "    sri.stock_code as code,\n" +
            "    sri.stock_name as name,\n" +
            "    sri.cur_time as curDate,\n" +
            "    sri.trade_volume as tradeVol,\n" +
            "    (sri.cur_price-sri.pre_close_price) as upDown,\n" +
            "    (sri.cur_price- sri.pre_close_price)/sri.pre_close_price as increase,\n" +
            "    sri.cur_price as tradePrice\n" +
            "from stock_rt_info as sri\n" +
            "order by sri.cur_time desc,upDown desc")
    List<StockUpDownDomain> getStockInfo(); // 股票涨跌信息

    List<Map> getStockUpdownCount(@Param("startDate") Date startDate, @Param("endDate") Date endDate, @Param("flag") Integer flag);

    @Select("select\n" +
            "    sri.stock_code as code,\n" +
            "    sri.stock_name as name,\n" +
            "    sri.pre_close_price as preClosePrice,\n" +
            "    sri.cur_price as tradePrice,\n" +
            "    sri.trade_amount as tradeAmt,\n" +
            "    sri.trade_volume as tradeVol,\n" +
            "    (sri.cur_price - sri.pre_close_price)/sri.pre_close_price as increase,\n" +
            "    (sri.cur_price - sri.pre_close_price) as upDown,\n" +
            "    (sri.max_price - sri.min_price)/sri.pre_close_price as amplitude,\n" +
            "    sri.cur_time as curDate\n" +
            "from stock_rt_info sri\n" +
            "order by increase desc\n" +
            "limit 4")
    List<UpStockUpDownDomain> getStockIncreaseList();

    List<Map> getSumAmtInfo(@Param("openDate") Date openDate, @Param("endDate") Date endDate, @Param("marketCodes") List<String> marketCodes);

    /**
     * 统计指定时间点下，各个涨跌区间内股票的个数
     * @param curDate
     * @return
     */
    List<Map> getIncreaseRangeInfoByDate(@Param("curDate") Date curDate);

    List<StockBlock> selectLatestStockBlockList(@Param("limit") Integer limit);





}

