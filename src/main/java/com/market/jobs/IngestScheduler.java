package com.market.jobs;

import com.market.service.IngestService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class IngestScheduler {

    private final IngestService ingestService;

    public IngestScheduler(com.market.service.IngestService ingestService) {
        this.ingestService = ingestService;
    }

    @Scheduled(fixedDelayString = "${market.ingest-interval-ms}")
    public void run() {
        try {
            var frame = ingestService.ingest();
            System.out.println("[ingest] " + frame.getCreatedOn() + " id=" + frame.getId());
        } catch (Exception e) {
            System.err.println("[ingest] failed: " + e.getMessage());
        }
    }
}