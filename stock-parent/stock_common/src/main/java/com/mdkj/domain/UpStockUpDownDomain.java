package com.mdkj.domain;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * 股票涨跌信息
 */
@ApiModel(description = "股票涨跌信息")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class UpStockUpDownDomain {
    @ExcelProperty(value = "股票编码", index = 0)
    private String code;

    @ExcelProperty(value = "股票名称", index = 1)
    private String name;

    @ExcelProperty(value = "前收盘价", index = 2)
    private BigDecimal preClosePrice;

    @ExcelProperty(value = "当前价格", index = 3)
    private BigDecimal tradePrice;

    @ExcelProperty(value = "交易量", index = 4)
    private BigDecimal tradeAmt;

    @ExcelProperty(value = "交易金额", index = 5)
    private BigDecimal tradeVol;

    @ExcelProperty(value = "涨跌比例", index = 6)
    private BigDecimal increase;

    @ExcelProperty(value = "涨跌金额", index = 7)
    private BigDecimal upDown;

    @ExcelProperty(value = "振幅", index = 8)
    private BigDecimal amplitude;

    @ExcelProperty(value = "当前日期", index = 9, format = "yyyyMMddHHmmss")
    private String curDate;
}

