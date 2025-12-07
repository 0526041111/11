package com.mdkj.service.impl;

import com.mdkj.domain.OuterMarketDomain;
import com.mdkj.domain.StockInfoConfig;
import com.mdkj.mapper.StockMapper;
import com.mdkj.service.StockOuterService;
import com.mdkj.utils.DateTimeUtil;
import org.joda.time.DateTime;
import org.joda.time.format.DateTimeFormat;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

@Service
public class StockOuterServiceImpl implements StockOuterService {
    @Autowired
    private StockInfoConfig stockInfoConfig;
    @Autowired
    private StockMapper stockMapper;
    @Override
    public List<OuterMarketDomain> getOuterMarketInfo() {
        Date curDate = DateTimeUtil.getLastDate4Stock(DateTime.now()).toDate();
        curDate = DateTime.parse("2021-12-28 09:31:00",
                DateTimeFormat.forPattern("yyyy-M-dd HH:mm:ss")).toDate();
        return Arrays.asList();
    }
}
