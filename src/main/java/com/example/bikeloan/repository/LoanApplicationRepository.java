package com.example.bikeloan.repository;

import com.example.bikeloan.entity.LoanApplication;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


public interface LoanApplicationRepository
        extends JpaRepository<LoanApplication, Long> {
    @Transactional
    @Modifying
    @Query("UPDATE LoanApplication l SET l.status = :status WHERE l.id = :id")
    void updateStatus(Long id, String status);
    long count();
    long countByStatus(String status);
    List<LoanApplication> findAllByOrderByIdAsc();
    boolean existsByNameAndBikeModelAndLoanAmount(
            String name,
            String bikeModel,
            double loanAmount
    );
    Page<LoanApplication> findAll(Pageable pageable);

    List<LoanApplication> findByStatusOrderByIdAsc(String status);
    Page<LoanApplication> findByStatus(String status, Pageable pageable);

    Page<LoanApplication> findByNameContainingIgnoreCase(String name, Pageable pageable);

    Page<LoanApplication> findByStatusAndNameContainingIgnoreCase(
            String status,
            String name,
            Pageable pageable
    );
    void deleteById(Long id);
    List<LoanApplication> findByNameIgnoreCase(String name);


}
