package com.example.bikeloan.controller;
import jakarta.servlet.http.HttpSession;
import java.util.List;
import org.springframework.web.bind.annotation.*;
import com.example.bikeloan.entity.LoanApplication;
import com.example.bikeloan.service.LoanApplicationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import java.io.ByteArrayOutputStream;
import java.io.PrintWriter;
import java.util.List;

@Controller
public class AdminController {
    private static final Logger log = LoggerFactory.getLogger(AdminController.class);


    private final LoanApplicationService service;

    public AdminController(LoanApplicationService service) {
        this.service = service;
    }

    @GetMapping("/admin")
    public String adminPage(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String name,
            Model model) {


        int size = 5;


        Page<LoanApplication> loanPage =
                service.getFilteredLoans(status, name, page, size);

        model.addAttribute("loans", loanPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", loanPage.getTotalPages());
        model.addAttribute("selectedStatus", status);
        model.addAttribute("searchName", name);

        model.addAttribute("total", service.getTotalCount());
        model.addAttribute("approved", service.getApprovedCount());
        model.addAttribute("pending", service.getPendingCount());
        model.addAttribute("rejected", service.getRejectedCount());

        return "admin-loan";
    }


    @GetMapping("/admin/loan/{id}")
    public String viewLoan(@PathVariable Long id, Model model) {

        LoanApplication loan = service.getLoanById(id);
        model.addAttribute("loan", loan);

        return "admin-loan-view";
    }
    @GetMapping("/admin/export")
    public ResponseEntity<byte[]> exportLoans() {

        List<LoanApplication> loans = service.getAllLoansList();

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PrintWriter writer = new PrintWriter(out);

        // CSV header
        writer.println("ID,Name,Bike Model,Loan Amount,Status");

        for (LoanApplication loan : loans) {
            writer.println(
                    loan.getId() + "," +
                            loan.getName() + "," +
                            loan.getBikeModel() + "," +
                            loan.getLoanAmount() + "," +
                            loan.getStatus()
            );
        }

        writer.flush();

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=loans.csv")
                .contentType(MediaType.TEXT_PLAIN)
                .body(out.toByteArray());
    }





    @PostMapping("/admin/approve/{id}")
    public String approve(@PathVariable Long id, HttpSession session) {

        if (session.getAttribute("admin") == null) {
            return "redirect:/login";
        }

        log.info("ADMIN approved loan ID {}", id);
        service.updateStatus(id, "APPROVED");
        service.logActivity("APPROVED", id);


        service.updateStatus(id, "APPROVED");
        return "redirect:/admin";
    }


    @PostMapping("/admin/reject/{id}")
    public String reject(@PathVariable Long id, HttpSession session) {

        if (session.getAttribute("admin") == null) {
            return "redirect:/login";
        }
        log.info("ADMIN rejected loan ID {}", id);
        service.updateStatus(id, "REJECTED");
        service.logActivity("REJECTED", id);

        service.updateStatus(id, "REJECTED");
        return "redirect:/admin";
    }


    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate(); // clears adminLoggedIn
        return "redirect:/login";
    }
    @PostMapping("/admin/delete/{id}")
    public String deleteLoan(@PathVariable Long id) {
        log.warn("ADMIN deleted loan ID {}", id);
        service.deleteLoan(id);
        service.deleteLoan(id);
        service.logActivity("DELETED", id);

        return "redirect:/admin";
    }
    @GetMapping("/admin/history")
    public String history(Model model) {
        model.addAttribute("activities", service.getAllActivities());
        return "admin-history";
    }






}
