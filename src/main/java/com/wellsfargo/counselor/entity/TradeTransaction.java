package com.wellsfargo.counselor.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class TradeTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long transactionId;

    @ManyToOne
    @JoinColumn(name = "portfolio_id", nullable = false)
    private Portfolio portfolio;

    @ManyToOne
    @JoinColumn(name = "security_id", nullable = false)
    private Security security;

    @Column(nullable = false)
    private String tradeType;

    @Column(nullable = false)
    private LocalDate tradeDate;

    @Column(nullable = false)
    private Double price;

    @Column(nullable = false)
    private Integer quantity;

    public TradeTransaction() {
    }

    public TradeTransaction(Portfolio portfolio, Security security, String tradeType, LocalDate tradeDate, Double price, Integer quantity) {
        this.portfolio = portfolio;
        this.security = security;
        this.tradeType = tradeType;
        this.tradeDate = tradeDate;
        this.price = price;
        this.quantity = quantity;
    }
}
