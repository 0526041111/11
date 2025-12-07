package com.mdkj.domain;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.List;

@ConfigurationProperties(prefix = "stock")
@Data
@Component
public class StockInfoConfig {
    /**
     * 内盘列表
     */
    private List<String> inner;
    /**
     * 外盘列表
     */
    private List<String> outer;
}
