package com.mdkj.domain;

import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class StockBlock {
    private String code;          // 板块代码
    private String name;          // 板块名称
    private BigDecimal avgPrice;  // 平均价
    private Integer companyCount; // 公司数量
    private BigDecimal upDownRate; // 涨幅
    private BigDecimal tradeVolume; // 成交量
    private BigDecimal tradeAmount; // 成交金额
    private Date currentDate;     // 当前日期
    
    // 如果接口返回字段名需要特定命名，可以添加getter方法
    public String getCname() {
        return this.name;
    }
    
    public Integer getCompanyname() {
        return this.companyCount;
    }
    
    public BigDecimal getExperict() {
        return this.avgPrice;
    }
    
    public BigDecimal getCnrate() {
        return this.upDownRate;
    }
    
    public BigDecimal getCradeam() {
        return this.tradeAmount;
    }
    
    public BigDecimal getCradevl() {
        return this.tradeVolume;
    }
}