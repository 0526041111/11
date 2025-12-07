package com.mdkj.mapper;

import com.mdkj.domain.UpStockUpDownDomain;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface StockIncreaseMapper {
    // 已有方法...
    List<UpStockUpDownDomain> getStockIncreaseList();
    
    // 新增批量插入方法
    @Insert("<script>" +
            "INSERT INTO stock_increase (code, name, pre_close_price, trade_price, " +
            "trade_amt, trade_vol, increase, up_down, amplitude, cur_date) " +
            "VALUES " +
            "<foreach collection='list' item='item' separator=','>" +
            "(#{item.code}, #{item.name}, #{item.preClosePrice}, #{item.tradePrice}, " +
            "#{item.tradeAmt}, #{item.tradeVol}, #{item.increase}, #{item.upDown}, " +
            "#{item.amplitude}, #{item.curDate})" +
            "</foreach>" +
            "</script>")
    void batchInsert(@Param("list") List<UpStockUpDownDomain> list);
}