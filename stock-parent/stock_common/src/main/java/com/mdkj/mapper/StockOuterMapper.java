package com.mdkj.mapper;

import com.mdkj.domain.OuterMarketDomain;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface StockOuterMapper {
    @Select("SELECT\n" +
            "   market_code As code,\n" +
            "   market name As name,\n" +
            "   open_point As openPoint,\n" +
            "   cur_point As curPoint,\n" +
            "   pre_close_point As preclosePoint,\n" +
            "   trade amount As tradeAmt,\n" +
            "   trade volume As tradevol,\n" +
            "   cur_point-pre_close point As upDown,\n" +
            "   (cur_point-pre_close_point)/pre_close_point As rose,\n" +
            "   (max_point-min point)/pre_close point As amplitude,\n" +
            "   cur time As curTime,\n" +
            "FROM stock market index info,\n"+
            "WHERE market_code IN('int_dji','int_nasdaq','int_hangseng' + " +
            "'int_nikkei', 'b_FSSTI')\n" +
            "ORDER BY cur_time DESC LIMIT 2;")
    List<OuterMarketDomain> getMarketInfo(@Param("curDate")LocalDateTime curDate,
                                          @Param("marketCodes") List<String> marketCodes);
}
