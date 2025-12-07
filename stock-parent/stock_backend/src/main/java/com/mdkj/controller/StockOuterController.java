package com.mdkj.controller;

import com.mdkj.service.StockOuterService;
import com.mdkj.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/quot")
public class StockOuterController {
    @Autowired
    private StockOuterService StockOuterService;
    @GetMapping("/outer/all")
    public R<?> getOuterMarketInfo(){
        return R.ok(StockOuterService.getOuterMarketInfo());
    }
}
