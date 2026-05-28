package com.tender.controller;

import com.tender.dto.BidDTO;
import com.tender.dto.ApiResponseDTO;
import com.tender.entity.User;
import com.tender.repository.UserRepository;
import com.tender.service.BidService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

/**
 * REST Controller for Bid management
 */
@RestController
@RequestMapping("/api/bids")
@Tag(name = "Bids", description = "Bid management endpoints")
@SecurityRequirement(name = "bearerAuth")
@CrossOrigin(origins = {"http://localhost:4200", "http://localhost:3000"})
public class BidController {

    @Autowired
    private BidService bidService;

    @Autowired
    private UserRepository userRepository;

    @PostMapping
    @Operation(summary = "Place a new bid")
    public ResponseEntity<ApiResponseDTO<BidDTO>> placeBid(
            @RequestBody BidDTO bidDTO,
            Authentication authentication) {
        String email = (String) authentication.getPrincipal();
        User bidder = userRepository.findByEmail(email).orElseThrow();
        BidDTO created = bidService.placeBid(bidDTO, bidder);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseDTO.success(created, "Bid placed successfully"));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update bid")
    public ResponseEntity<ApiResponseDTO<BidDTO>> updateBid(
            @PathVariable Long id,
            @RequestBody BidDTO bidDTO,
            Authentication authentication) {
        String email = (String) authentication.getPrincipal();
        User bidder = userRepository.findByEmail(email).orElseThrow();
        BidDTO updated = bidService.updateBid(id, bidDTO, bidder);
        return ResponseEntity.ok(ApiResponseDTO.success(updated, "Bid updated successfully"));
    }

    @GetMapping("/tender/{tenderId}")
    @Operation(summary = "Get bids for a tender")
    public ResponseEntity<ApiResponseDTO<Page<BidDTO>>> getBidsForTender(
            @PathVariable Long tenderId,
            Pageable pageable) {
        Page<BidDTO> bids = bidService.getBidsForTender(tenderId, pageable);
        return ResponseEntity.ok(ApiResponseDTO.success(bids, "Bids retrieved successfully"));
    }

    @GetMapping("/my-bids")
    @Operation(summary = "Get my bids")
    public ResponseEntity<ApiResponseDTO<Page<BidDTO>>> getMyBids(
            Authentication authentication,
            Pageable pageable) {
        String email = (String) authentication.getPrincipal();
        User bidder = userRepository.findByEmail(email).orElseThrow();
        Page<BidDTO> bids = bidService.getBidsFromBidder(bidder.getId(), pageable);
        return ResponseEntity.ok(ApiResponseDTO.success(bids, "Your bids retrieved successfully"));
    }

    @PutMapping("/{id}/accept")
    @Operation(summary = "Accept a bid")
    public ResponseEntity<ApiResponseDTO<Void>> acceptBid(@PathVariable Long id) {
        bidService.acceptBid(id);
        return ResponseEntity.ok(ApiResponseDTO.success(null, "Bid accepted successfully"));
    }
}
