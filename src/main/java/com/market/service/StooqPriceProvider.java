package com.market.service;

import com.market.client.MarketPriceClient;
import com.market.client.StooqClient;
import com.market.config.MarketProperties;
import com.market.dto.TickerResponse;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Primary
@Service
public class StooqPriceProvider implements MarketPriceClient {

    private final StooqClient client;
    private final MarketProperties marketProperties;

    public StooqPriceProvider(StooqClient client, MarketProperties marketProperties) {
        this.client = client;
        this.marketProperties = marketProperties;
    }

    @Override
    public List<TickerResponse> getLatestPrice(List<String> tickers) {
        List<TickerResponse> out = new ArrayList<>();

        for (String t : tickers) {
            String symbol = t;                // keep your internal symbol
            String stooqSymbol = toStooq(t);  // e.g. SPY -> SPY.US
            try {
                String csv = client.quoteCsv(stooqSymbol, "sd2t2ohlcvn", "", "csv");
                TickerResponse tr = parse(csv, symbol);
                if (tr != null) out.add(tr);
            } catch (Exception ignored) {}

            try { Thread.sleep(75); } catch (InterruptedException ignored) {}
        }
        return out;
    }

    private String toStooq(String t) {
        if (t.contains(".")) return t;
        return t + ".US";
    }

    private TickerResponse parse(String csv, String symbol) {
        // CSV: Symbol,Date,Time,Open,High,Low,Close,Volume,Name
        if (csv == null) return null;
        String[] lines = csv.split("\\R");
        if (lines.length < 2) return null;

        String[] cols = lines[1].split(",", -1);
        if (cols.length < 9) return null;

        try {
            BigDecimal price = new BigDecimal(cols[6]);
            String name = cols[8] == null ? "" : cols[8].trim();
            String category = resolveCategory(symbol);
            return new TickerResponse(category, symbol, name, price);
        } catch (Exception e) {
            return null;
        }
    }

    private String resolveCategory(String symbol) {
        if (marketProperties == null) return "";
        var map = marketProperties.getTickerCategory();
        if (map == null) return "";
        return map.getOrDefault(symbol, "");
    }
}