package com.market.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Spring automatically converts
 * ingest-interval-ms → ingestIntervalMs,
 * ticker-category → tickerCategory.
 */
@ConfigurationProperties(prefix = "market")
@Getter
@Setter
public class MarketProperties {

    private long ingestIntervalMs = 300000;
    private List<String> tickers = List.of("SPY", "GLD", "QQQ");
    private Map<String, String> tickerCategory = new LinkedHashMap<>();

}
