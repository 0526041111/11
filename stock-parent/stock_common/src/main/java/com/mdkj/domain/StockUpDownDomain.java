package com.mdkj.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
@ApiModel(description = "股票交易值")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StockUpDownDomain {
    /**
     *交易量
     */
    @ApiModelProperty(value="交易量")
    private BigDecimal tradeAmt;

    /**
     *前收盘价
     */
    @ApiModelProperty(value="前收盘价")
    private BigDecimal preCloser;
    /**
     *股票编码
     */
    @ApiModelProperty(value="c")
    private BigDecimal amplitude;
    /**
     *股票编码
     */
    @ApiModelProperty(value="股票编码")
    private Long code;
    /**
     *股票名称
     */
    @ApiModelProperty(value="股票名称")
    private String name;
    /**
     *当前日期
     */
    @ApiModelProperty(value="当前日期")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime curDate;
    /**
     *交易金额
     */
    @ApiModelProperty(value="交易金额")
    private BigDecimal tradeVol;
    /**
     *涨跌
     */
    @ApiModelProperty(value="涨跌")
    private BigDecimal increase;
    /**
     *
     */
    @ApiModelProperty(value="涨幅")
    private BigDecimal upDown;
    /**
     *
     */
    @ApiModelProperty(value="当前价格")
    private BigDecimal tradePrice;

}
