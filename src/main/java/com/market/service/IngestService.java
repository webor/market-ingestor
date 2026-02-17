package com.market.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.market.client.MarketPriceClient;
import com.market.config.MarketProperties;
import com.market.dto.TickerResponse;
import com.market.entity.PriceFrame;
import com.market.repository.PriceFrameRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class IngestService {

    private final MarketProperties marketProperties;
    private final MarketPriceClient marketPriceClient;
    private final PriceFrameRepository priceFrameRepository;
    private final ObjectMapper objectMapper =  new ObjectMapper();

    public IngestService(MarketProperties marketProperties, MarketPriceClient marketPriceClient, PriceFrameRepository priceFrameRepository) {
        this.marketProperties = marketProperties;
        this.marketPriceClient = marketPriceClient;
        this.priceFrameRepository = priceFrameRepository;
     }

     public PriceFrame ingest() {
         List<String> tickers = marketProperties.getTickers();
         List<TickerResponse> priceList = marketPriceClient.getLatestPrice(tickers);
         if (priceList.isEmpty()) {
             throw new IllegalStateException("No prices fetched from provider.");
         }
         try {
             String json = objectMapper.writeValueAsString(priceList);
             LocalDateTime localDateTime = LocalDateTime.ofInstant(Instant.now(), java.time.ZoneId.systemDefault());
             PriceFrame frame = new PriceFrame(localDateTime, json);
             return priceFrameRepository.save(frame);
         } catch (Exception e) {
             throw new RuntimeException("Failed to serialize prices to JSON", e);
         }
     }

    public PriceFrame latest() {
        return priceFrameRepository.findFirstByOrderByCreatedOnDesc();
    }

    public List<PriceFrame> frames(int limit) {
        int safe = Math.min(Math.max(limit, 1), 500);
        return priceFrameRepository.findAllByOrderByCreatedOnDesc(PageRequest.of(0, safe));
    }


}
