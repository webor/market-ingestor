package com.market.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "stooq", url = "https://stooq.com")
public interface StooqClient {

    @GetMapping(value = "/q/l/", produces = "text/csv")
    String quoteCsv(
            @RequestParam("s") String symbol,
            @RequestParam("f") String fields,
            @RequestParam("h") String header,
            @RequestParam("e") String format
    );
}