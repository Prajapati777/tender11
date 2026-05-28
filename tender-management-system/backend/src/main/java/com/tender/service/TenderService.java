package com.tender.service;

import com.tender.dto.TenderDTO;
import com.tender.entity.Tender;
import com.tender.entity.User;
import com.tender.entity.Category;
import com.tender.exception.ResourceNotFoundException;
import com.tender.repository.TenderRepository;
import com.tender.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.stream.Collectors;

/**
 * Service for Tender management
 */
@Service
@Transactional
public class TenderService {

    @Autowired
    private TenderRepository tenderRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    public TenderDTO createTender(TenderDTO tenderDTO, User createdBy) {
        Category category = categoryRepository.findById(tenderDTO.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));

        Tender tender = Tender.builder()
                .title(tenderDTO.getTitle())
                .description(tenderDTO.getDescription())
                .category(category)
                .budget(tenderDTO.getBudget())
                .deadline(LocalDateTime.parse(tenderDTO.getDeadline()))
                .location(tenderDTO.getLocation())
                .createdBy(createdBy)
                .status(Tender.TenderStatus.OPEN)
                .viewsCount(0)
                .isFeatured(false)
                .build();

        Tender savedTender = tenderRepository.save(tender);
        return convertToDTO(savedTender);
    }

    public TenderDTO getTenderById(Long id) {
        Tender tender = tenderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tender not found"));
        tender.setViewsCount(tender.getViewsCount() + 1);
        tenderRepository.save(tender);
        return convertToDTO(tender);
    }

    public Page<TenderDTO> getAllActiveTenders(Pageable pageable) {
        return tenderRepository.findByStatus(Tender.TenderStatus.OPEN, pageable)
                .map(this::convertToDTO);
    }

    public Page<TenderDTO> getTendersByCategory(Long categoryId, Pageable pageable) {
        return tenderRepository.findByCategoryId(categoryId, pageable)
                .map(this::convertToDTO);
    }

    public Page<TenderDTO> getTendersByClient(Long clientId, Pageable pageable) {
        User client = new User();
        client.setId(clientId);
        return tenderRepository.findByCreatedBy(client, pageable)
                .map(this::convertToDTO);
    }

    public TenderDTO updateTender(Long id, TenderDTO tenderDTO) {
        Tender tender = tenderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tender not found"));

        if (tenderDTO.getTitle() != null) tender.setTitle(tenderDTO.getTitle());
        if (tenderDTO.getDescription() != null) tender.setDescription(tenderDTO.getDescription());
        if (tenderDTO.getBudget() != null) tender.setBudget(tenderDTO.getBudget());
        if (tenderDTO.getLocation() != null) tender.setLocation(tenderDTO.getLocation());

        Tender updatedTender = tenderRepository.save(tender);
        return convertToDTO(updatedTender);
    }

    public void deleteTender(Long id) {
        Tender tender = tenderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tender not found"));
        tenderRepository.delete(tender);
    }

    public void closeTender(Long id) {
        Tender tender = tenderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tender not found"));
        tender.setStatus(Tender.TenderStatus.CLOSED);
        tenderRepository.save(tender);
    }

    private TenderDTO convertToDTO(Tender tender) {
        return TenderDTO.builder()
                .id(tender.getId())
                .title(tender.getTitle())
                .description(tender.getDescription())
                .categoryId(tender.getCategory().getId())
                .budget(tender.getBudget())
                .deadline(tender.getDeadline().toString())
                .location(tender.getLocation())
                .status(tender.getStatus().toString())
                .viewsCount(tender.getViewsCount())
                .isFeatured(tender.getIsFeatured())
                .createdAt(tender.getCreatedAt().toString())
                .updatedAt(tender.getUpdatedAt().toString())
                .bidCount(tender.getBids().size())
                .build();
    }
}
