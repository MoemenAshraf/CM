package com.example.investigation_system.domain;

import com.example.investigation_system.enums.CaseStatus;
import com.example.investigation_system.enums.PriorityLevel;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "cases")
public class Case {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Enumerated(EnumType.STRING)
    private CaseStatus status;

    @Enumerated(EnumType.STRING)
    private PriorityLevel priorityLevel;

    private String description;

    private LocalDateTime openedDate;

    private LocalDateTime closedDate;

    @ManyToMany
    @JoinTable(name="case_officers",
    joinColumns = @JoinColumn(name="case_id"),
    inverseJoinColumns=@JoinColumn(name="officer_id")
    )
    private List<Officer> assignedOfficers;

    @ManyToMany
    @JoinTable(
            name = "case_suspects",
            joinColumns = @JoinColumn(name = "case_id"),
            inverseJoinColumns = @JoinColumn(name = "suspect_id")
    )
    private List<Suspect> suspects;


    @OneToMany(mappedBy = "caseEntity")
    private List<Order> orders;

}
