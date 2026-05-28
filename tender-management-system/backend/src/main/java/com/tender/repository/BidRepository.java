package com.tender.repository;

import com.tender.entity.Bid;
import com.tender.entity.Tender;
import com.tender.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

/**
 * Repository for Bid entity
 */
@Repository
public interface BidRepository extends JpaRepository<Bid, Long> {
    Page<Bid> findByTender(Tender tender, Pageable pageable);
    Page<Bid> findByBidder(User bidder, Pageable pageable);
    Page<Bid> findByStatus(Bid.BidStatus status, Pageable pageable);
    Optional<Bid> findByTenderAndBidder(Tender tender, User bidder);
    List<Bid> findByTenderAndStatus(Tender tender, Bid.BidStatus status);
    List<Bid> findByTender(Tender tender);
}
