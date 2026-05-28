package com.tender.service;

import com.tender.dto.BidDTO;
import com.tender.entity.Bid;
import com.tender.entity.Tender;
import com.tender.entity.User;
import com.tender.entity.Notification;
import com.tender.exception.BadRequestException;
import com.tender.exception.ResourceNotFoundException;
import com.tender.repository.BidRepository;
import com.tender.repository.TenderRepository;
import com.tender.repository.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service for Bid management
 */
@Service
@Transactional
public class BidService {

    @Autowired
    private BidRepository bidRepository;

    @Autowired
    private TenderRepository tenderRepository;

    @Autowired
    private NotificationRepository notificationRepository;

    public BidDTO placeBid(BidDTO bidDTO, User bidder) {
        Tender tender = tenderRepository.findById(bidDTO.getTenderId())
                .orElseThrow(() -> new ResourceNotFoundException("Tender not found"));

        if (tender.getDeadline().isBefore(LocalDateTime.now())) {
            throw new BadRequestException("Bid deadline has passed");
        }

        if (bidRepository.findByTenderAndBidder(tender, bidder).isPresent()) {
            throw new BadRequestException("You have already placed a bid on this tender");
        }

        Bid bid = Bid.builder()
                .tender(tender)
                .bidder(bidder)
                .bidAmount(bidDTO.getBidAmount())
                .proposal(bidDTO.getProposal())
                .status(Bid.BidStatus.PENDING)
                .isShortlisted(false)
                .build();

        Bid savedBid = bidRepository.save(bid);

        // Create notification for tender owner
        Notification notification = Notification.builder()
                .user(tender.getCreatedBy())
                .title("New Bid Placed")
                .message(bidder.getName() + " placed a bid of " + bidDTO.getBidAmount() + " on your tender")
                .type(Notification.NotificationType.BID_PLACED)
                .relatedTenderId(tender.getId())
                .relatedBidId(savedBid.getId())
                .isRead(false)
                .build();
        notificationRepository.save(notification);

        return convertToDTO(savedBid);
    }

    public BidDTO updateBid(Long bidId, BidDTO bidDTO, User bidder) {
        Bid bid = bidRepository.findById(bidId)
                .orElseThrow(() -> new ResourceNotFoundException("Bid not found"));

        if (!bid.getBidder().getId().equals(bidder.getId())) {
            throw new BadRequestException("You can only update your own bids");
        }

        if (bid.getTender().getDeadline().isBefore(LocalDateTime.now())) {
            throw new BadRequestException("Cannot update bid after deadline");
        }

        bid.setBidAmount(bidDTO.getBidAmount());
        bid.setProposal(bidDTO.getProposal());

        Bid updatedBid = bidRepository.save(bid);
        return convertToDTO(updatedBid);
    }

    @Transactional
    public void acceptBid(Long bidId) {
        Bid acceptedBid = bidRepository.findById(bidId)
                .orElseThrow(() -> new ResourceNotFoundException("Bid not found"));

        Tender tender = acceptedBid.getTender();
        acceptedBid.setStatus(Bid.BidStatus.ACCEPTED);
        bidRepository.save(acceptedBid);

        // Reject all other bids for this tender
        List<Bid> otherBids = bidRepository.findByTenderAndStatus(tender, Bid.BidStatus.PENDING);
        for (Bid bid : otherBids) {
            if (!bid.getId().equals(acceptedBid.getId())) {
                bid.setStatus(Bid.BidStatus.REJECTED);
                bidRepository.save(bid);

                // Send rejection notification
                Notification rejectionNotification = Notification.builder()
                        .user(bid.getBidder())
                        .title("Bid Rejected")
                        .message("Your bid for tender '" + tender.getTitle() + "' has been rejected")
                        .type(Notification.NotificationType.BID_REJECTED)
                        .relatedTenderId(tender.getId())
                        .relatedBidId(bid.getId())
                        .isRead(false)
                        .build();
                notificationRepository.save(rejectionNotification);
            }
        }

        // Update tender status
        tender.setStatus(Tender.TenderStatus.ASSIGNED);
        tender.setAssignedTo(acceptedBid.getBidder());
        tenderRepository.save(tender);

        // Send acceptance notification
        Notification acceptanceNotification = Notification.builder()
                .user(acceptedBid.getBidder())
                .title("Bid Accepted")
                .message("Your bid for tender '" + tender.getTitle() + "' has been accepted!")
                .type(Notification.NotificationType.BID_ACCEPTED)
                .relatedTenderId(tender.getId())
                .relatedBidId(acceptedBid.getId())
                .isRead(false)
                .build();
        notificationRepository.save(acceptanceNotification);
    }

    public Page<BidDTO> getBidsForTender(Long tenderId, Pageable pageable) {
        Tender tender = tenderRepository.findById(tenderId)
                .orElseThrow(() -> new ResourceNotFoundException("Tender not found"));
        return bidRepository.findByTender(tender, pageable)
                .map(this::convertToDTO);
    }

    public Page<BidDTO> getBidsFromBidder(Long bidderId, Pageable pageable) {
        User bidder = new User();
        bidder.setId(bidderId);
        return bidRepository.findByBidder(bidder, pageable)
                .map(this::convertToDTO);
    }

    private BidDTO convertToDTO(Bid bid) {
        return BidDTO.builder()
                .id(bid.getId())
                .tenderId(bid.getTender().getId())
                .bidderId(bid.getBidder().getId())
                .bidAmount(bid.getBidAmount())
                .proposal(bid.getProposal())
                .attachmentUrl(bid.getAttachmentUrl())
                .status(bid.getStatus().toString())
                .isShortlisted(bid.getIsShortlisted())
                .feedback(bid.getFeedback())
                .createdAt(bid.getCreatedAt().toString())
                .updatedAt(bid.getUpdatedAt().toString())
                .build();
    }
}
