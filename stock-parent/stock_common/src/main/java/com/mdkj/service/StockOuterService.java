package com.mdkj.service;

import com.mdkj.domain.OuterMarketDomain;

import java.util.List;

public interface StockOuterService {

    List<OuterMarketDomain> getOuterMarketInfo();
}