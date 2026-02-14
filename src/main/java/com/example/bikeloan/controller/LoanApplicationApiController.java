package com.example.bikeloan.controller;

import com.example.bikeloan.entity.LoanApplication;
import com.example.bikeloan.service.LoanApplicationService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/loans")
public class LoanApplicationApiController {

    private final LoanApplicationService service;

    public LoanApplicationApiController(LoanApplicationService service) {
        this.service = service;
    }

    // 1️⃣ Get all loans
    @GetMapping
    public List<LoanApplication> getAllLoans() {
        return service.getAllLoans();
    }

    // 2️⃣ Dashboard stats
    @GetMapping("/stats")
    public Map<String, Long> getStats() {
        Map<String, Long> stats = new HashMap<>();
        stats.put("total", service.getTotalCount());
        stats.put("approved", service.getApprovedCount());
        stats.put("pending", service.getPendingCount());
        stats.put("rejected", service.getRejectedCount());
        return stats;
    }

    // 3️⃣ Approve loan
    @PostMapping("/{id}/approve")
    public void approveLoan(@PathVariable Long id) {
        service.updateLoanStatus(id, "APPROVED");
    }

    // 4️⃣ Reject loan
    @PostMapping("/{id}/reject")
    public void rejectLoan(@PathVariable Long id) {
        service.updateLoanStatus(id, "REJECTED");
    }
}
