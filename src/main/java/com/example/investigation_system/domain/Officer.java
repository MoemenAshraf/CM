package com.example.investigation_system.domain;

import com.example.investigation_system.enums.EmploymentStatus;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "officers")
public class Officer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String badgeNumber;

    private String rank;
    private String firstName;
    private String lastName;
    private String phone;
    private String email;
    private String department;

    @Enumerated(EnumType.STRING)
    private EmploymentStatus status;

    @ManyToMany(mappedBy = "assignedOfficers")
    private List<Case> assignedCases;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;
}
