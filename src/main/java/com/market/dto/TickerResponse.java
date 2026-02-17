package com.market.dto;

import java.math.BigDecimal;

public record TickerResponse(String category, String symbol, String name, BigDecimal price) { }
