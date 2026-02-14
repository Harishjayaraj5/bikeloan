package com.example.bikeloan.controller;

import com.example.bikeloan.entity.LoanApplication;
import com.example.bikeloan.service.LoanApplicationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class UserStatusController {

    private final LoanApplicationService service;

    public UserStatusController(LoanApplicationService service) {
        this.service = service;
    }

    @GetMapping("/status")
    public String checkStatus(
            @RequestParam(required = false) String name,
            Model model) {

        if (name != null && !name.isEmpty()) {
            List<LoanApplication> loans = service.findByName(name);
            model.addAttribute("loans", loans);
        }

        return "status";
    }
}
