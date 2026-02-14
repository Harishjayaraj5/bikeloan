package com.example.bikeloan.api;

import com.example.bikeloan.entity.LoanApplication;
import com.example.bikeloan.service.LoanApplicationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class LoanApiController {

    private final LoanApplicationService service;

    public LoanApiController(LoanApplicationService service) {
        this.service = service;
    }

    // Apply loan
    @PostMapping("/loans")
    public LoanApplication applyLoan(@RequestBody LoanApplication loan) {
        loan.setStatus("PENDING");
        return service.saveAndReturn(loan);
    }

    // Admin: get all loans
    @GetMapping("/admin/loans")
    public List<LoanApplication> getAllLoans() {
        return service.getAllLoans();
    }

    // Approve loan
    @PutMapping("/admin/loans/{id}/approve")
    public void approve(@PathVariable Long id) {
        service.updateStatus(id, "APPROVED");
    }

    // Reject loan
    @PutMapping("/admin/loans/{id}/reject")
    public void reject(@PathVariable Long id) {
        service.updateStatus(id, "REJECTED");
    }
}
