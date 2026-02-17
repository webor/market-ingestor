package com.market.controller;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.market.dto.TickerResponse;
import com.market.entity.PriceFrame;
import com.market.service.IngestService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/market")
public class MarketController {

    private final IngestService ingestService;
    private final ObjectMapper om = new ObjectMapper();

    public MarketController(IngestService ingestService) {
        this.ingestService = ingestService;
    }

    @PostMapping("/ingest")
    public Map<String, Object> manualIngest() {
        PriceFrame frame = ingestService.ingest();
        return Map.of(
                "id", frame.getId(),
                "ts", frame.getCreatedOn(),
                "prices", parse(frame.getPricesJson())
        );
    }

    @GetMapping("/latest")
    public Object latest() {
        PriceFrame frame = ingestService.latest();
        if (frame == null) return null;
        return Map.of(
                "id", frame.getId(),
                "ts", frame.getCreatedOn(),
                "prices", parse(frame.getPricesJson())
        );
    }

    @GetMapping("/frames")
    public List<Map<String, Object>> frames(@RequestParam(defaultValue = "50") int limit) {
        return ingestService.frames(limit).stream().map(f -> Map.of(
                "id", f.getId(),
                "ts", f.getCreatedOn(),
                "prices", parse(f.getPricesJson())
        )).toList();
    }

    private List<TickerResponse> parse(String json) {
        try {
            //noinspection unchecked
            return om.readValue(json, new TypeReference<List<TickerResponse>>() {});
        } catch (Exception e) {
            return List.of();
        }
    }
}
