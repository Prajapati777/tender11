package com.tender.controller;

import com.tender.dto.TenderDTO;
import com.tender.dto.ApiResponseDTO;
import com.tender.entity.Tender;
import com.tender.entity.User;
import com.tender.repository.UserRepository;
import com.tender.security.JwtTokenProvider;
import com.tender.service.TenderService;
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
 * REST Controller for Tender management
 */
@RestController
@RequestMapping("/api/tenders")
@Tag(name = "Tenders", description = "Tender management endpoints")
@CrossOrigin(origins = {"http://localhost:4200", "http://localhost:3000"})
public class TenderController {

    @Autowired
    private TenderService tenderService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @GetMapping
    @Operation(summary = "Get all active tenders")
    public ResponseEntity<ApiResponseDTO<Page<TenderDTO>>> getAllTenders(Pageable pageable) {
        Page<TenderDTO> tenders = tenderService.getAllActiveTenders(pageable);
        return ResponseEntity.ok(ApiResponseDTO.success(tenders, "Tenders retrieved successfully"));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get tender by ID")
    public ResponseEntity<ApiResponseDTO<TenderDTO>> getTenderById(@PathVariable Long id) {
        TenderDTO tender = tenderService.getTenderById(id);
        return ResponseEntity.ok(ApiResponseDTO.success(tender, "Tender retrieved successfully"));
    }

    @GetMapping("/category/{categoryId}")
    @Operation(summary = "Get tenders by category")
    public ResponseEntity<ApiResponseDTO<Page<TenderDTO>>> getTendersByCategory(
            @PathVariable Long categoryId,
            Pageable pageable) {
        Page<TenderDTO> tenders = tenderService.getTendersByCategory(categoryId, pageable);
        return ResponseEntity.ok(ApiResponseDTO.success(tenders, "Tenders retrieved successfully"));
    }

    @PostMapping
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Create new tender (Client only)")
    public ResponseEntity<ApiResponseDTO<TenderDTO>> createTender(
            @RequestBody TenderDTO tenderDTO,
            Authentication authentication) {
        String email = (String) authentication.getPrincipal();
        User user = userRepository.findByEmail(email).orElseThrow();
        TenderDTO created = tenderService.createTender(tenderDTO, user);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseDTO.success(created, "Tender created successfully"));
    }

    @PutMapping("/{id}")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Update tender")
    public ResponseEntity<ApiResponseDTO<TenderDTO>> updateTender(
            @PathVariable Long id,
            @RequestBody TenderDTO tenderDTO) {
        TenderDTO updated = tenderService.updateTender(id, tenderDTO);
        return ResponseEntity.ok(ApiResponseDTO.success(updated, "Tender updated successfully"));
    }

    @DeleteMapping("/{id}")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Delete tender")
    public ResponseEntity<ApiResponseDTO<Void>> deleteTender(@PathVariable Long id) {
        tenderService.deleteTender(id);
        return ResponseEntity.ok(ApiResponseDTO.success(null, "Tender deleted successfully"));
    }

    @PutMapping("/{id}/close")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Close tender")
    public ResponseEntity<ApiResponseDTO<Void>> closeTender(@PathVariable Long id) {
        tenderService.closeTender(id);
        return ResponseEntity.ok(ApiResponseDTO.success(null, "Tender closed successfully"));
    }
}
