package com.example.bikeloan.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class AdminActivity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String action; // APPROVED / REJECTED / DELETED

    private Long loanId;

    private LocalDateTime timestamp;

    public AdminActivity() {}

    public AdminActivity(String action, Long loanId) {
        this.action = action;
        this.loanId = loanId;
        this.timestamp = LocalDateTime.now();
    }

    // getters and setters
    public Long getId() { return id; }
    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }
    public Long getLoanId() { return loanId; }
    public void setLoanId(Long loanId) { this.loanId = loanId; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}
