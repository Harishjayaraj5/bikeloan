package com.example.bikeloan.service;

import com.example.bikeloan.entity.AdminActivity;
import com.example.bikeloan.entity.LoanApplication;
import com.example.bikeloan.repository.AdminActivityRepository;
import com.example.bikeloan.repository.LoanApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LoanApplicationService {

    private final LoanApplicationRepository repository;

    public LoanApplicationService(LoanApplicationRepository repository) {
        this.repository = repository;
    }
    public LoanApplication saveLoan(LoanApplication loan) {

        boolean exists = repository.existsByNameAndBikeModelAndLoanAmount(
                loan.getName(),
                loan.getBikeModel(),
                loan.getLoanAmount()
        );

        if (exists) {
            throw new RuntimeException("Duplicate loan application");
        }

        return repository.save(loan);   // 👈 RETURN it
    }

    public Page<LoanApplication> getAllLoans(int page, int size) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("id").ascending()
        );
        return repository.findAll(pageable);
    }



    public List<LoanApplication> getAllLoansList() {
        return repository.findAll();
    }


    public List<LoanApplication> getAllLoans() {
        return repository.findAllByOrderByIdAsc();
    }

    public void updateLoanStatus(Long id, String status) {
        repository.updateStatus(id, status);
    }

    public long getTotalCount() {
        return repository.count();
    }

    public long getApprovedCount() {
        return repository.countByStatus("APPROVED");
    }

    public long getPendingCount() {
        return repository.countByStatus("PENDING");
    }

    public long getRejectedCount() {
        return repository.countByStatus("REJECTED");
    }
    public List<LoanApplication> getLoansByStatus(String status) {
        return repository.findByStatusOrderByIdAsc(status);
    }

    public List<LoanApplication> getAllLoansOrdered() {
        return repository.findAll(Sort.by(Sort.Direction.ASC, "id"));
    }

    public Page<LoanApplication> getFilteredLoans(
            String status,
            String name,
            int page,
            int size) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("id").descending()
        );

        boolean hasStatus = status != null && !status.isEmpty();
        boolean hasName = name != null && !name.isEmpty();

        if (hasStatus && hasName) {
            return repository.findByStatusAndNameContainingIgnoreCase(
                    status, name, pageable);
        }

        if (hasStatus) {
            return repository.findByStatus(status, pageable);
        }

        if (hasName) {
            return repository.findByNameContainingIgnoreCase(name, pageable);
        }

        return repository.findAll(pageable);
    }
    public void deleteLoan(Long id) {
        repository.deleteById(id);
    }
    public LoanApplication getLoanById(Long id) {
        return repository.findById(id).orElseThrow();
    }
    public List<LoanApplication> findByName(String name) {
        return repository.findByNameIgnoreCase(name);
    }
    public void updateStatus(Long id, String status) {
        LoanApplication loan = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Loan not found"));

        loan.setStatus(status);
        repository.save(loan);
    }
    public LoanApplication saveAndReturn(LoanApplication loan) {
        saveLoan(loan);
        return loan;
    }
    @Autowired
    private AdminActivityRepository activityRepository;

    public void logActivity(String action, Long loanId) {
        activityRepository.save(new AdminActivity(action, loanId));
    }
    public List<AdminActivity> getAllActivities() {
        return activityRepository.findAll();
    }







}
