package com.mdkj.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class OuterMarketDomain {
    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 大盘编码
     */
    private String code;
    /**
     * 指数名称
     */
    private String name;
    /**
     * 开盘价
     */
    private BigDecimal openPoint;
    /**
     * 当前价
     */
    private BigDecimal curPoint;
    /**
     * 前收盘点
     */
    private BigDecimal preClosePoint;
    /**
     * 成交量
     */
    private Long tradeAmt;
    /**
     * 成交额
     */
    private BigDecimal tradeVolume;
    /**
     * 涨跌值
     */
    private BigDecimal upDown;
    /**
     * 涨幅
     */
    private BigDecimal rose;
    /**
     * 振幅
     */
    private BigDecimal amplitude;
    /**
     * 时间
     */
    private LocalDateTime curTime;
}
