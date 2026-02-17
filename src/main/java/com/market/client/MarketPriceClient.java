package com.market.client;

import com.market.dto.TickerResponse;

import java.util.List;

public interface MarketPriceClient {
    public List<TickerResponse> getLatestPrice(List<String> ticker);
}
