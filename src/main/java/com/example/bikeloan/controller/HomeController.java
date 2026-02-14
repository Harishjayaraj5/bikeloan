package com.example.bikeloan.controller;

import com.example.bikeloan.entity.LoanApplication;
import com.example.bikeloan.service.LoanApplicationService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class HomeController {

    private final LoanApplicationService service;

    public HomeController(LoanApplicationService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("loanApplication", new LoanApplication());
        return "index";
    }

    @GetMapping("/result/{id}")
    public String result(@PathVariable Long id, Model model) {

        LoanApplication loan = service.getLoanById(id);
        model.addAttribute("loan", loan);

        return "result";
    }

    @PostMapping("/apply")
    public String submitLoan(
            @Valid @ModelAttribute("loanApplication") LoanApplication loan,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {
            return "index";
        }

        try {
            loan.setStatus("PENDING");
            LoanApplication savedLoan = service.saveLoan(loan);

            return "redirect:/result/" + savedLoan.getId();

        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            return "index";
        }
    }
}
