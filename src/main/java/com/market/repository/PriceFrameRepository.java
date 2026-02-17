package com.market.repository;

import com.market.entity.PriceFrame;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PriceFrameRepository extends JpaRepository<PriceFrame, Long> {

    PriceFrame findFirstByOrderByCreatedOnDesc();

    List<PriceFrame> findAllByOrderByCreatedOnDesc(Pageable pageable);
}
