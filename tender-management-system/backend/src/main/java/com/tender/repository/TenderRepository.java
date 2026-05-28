package com.tender.repository;

import com.tender.entity.Tender;
import com.tender.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * Repository for Tender entity
 */
@Repository
public interface TenderRepository extends JpaRepository<Tender, Long> {
    Page<Tender> findByStatus(Tender.TenderStatus status, Pageable pageable);
    Page<Tender> findByCreatedBy(User createdBy, Pageable pageable);
    Page<Tender> findByCategoryId(Long categoryId, Pageable pageable);
    
    @Query("SELECT t FROM Tender t WHERE t.status = :status AND t.location = :location")
    Page<Tender> findByStatusAndLocation(@Param("status") Tender.TenderStatus status, 
                                        @Param("location") String location, 
                                        Pageable pageable);
    
    List<Tender> findByStatusOrderByDeadlineAsc(Tender.TenderStatus status);
}
