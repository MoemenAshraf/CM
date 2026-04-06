package com.example.investigation_system.domain;

import com.example.investigation_system.enums.OrderStatus;
import com.example.investigation_system.enums.OrderType;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String orderNumber;

    @Enumerated(EnumType.STRING)
    private OrderType type;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    private LocalDateTime issuedDate;
    private LocalDateTime expiryDate;

    private String notes;

    @ManyToOne
    @JoinColumn(name = "issued_by")
    private Officer issuedBy;

    @ManyToOne
    @JoinColumn(name = "approved_by")
    private Officer approvedBy;

    @ManyToOne
    @JoinColumn(name = "case_id")
    private Case caseEntity;

    @ManyToOne
    @JoinColumn(name = "suspect_id")
    private Suspect suspect;
}
