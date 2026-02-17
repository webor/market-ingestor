package com.market.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "price_frames")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PriceFrame {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="created_on", nullable = false)
    private LocalDateTime createdOn;

    /**
     * JSON string: {"SPY": 612.34, "GLD": 193.45, ...}
     */
    @Column(nullable = false, columnDefinition = "TEXT")
    private String pricesJson;

    public PriceFrame(LocalDateTime createdOn, String pricesJson) {
        this.createdOn = createdOn;
        this.pricesJson = pricesJson;
    }

}
