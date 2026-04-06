package com.example.investigation_system.domain;

import com.example.investigation_system.enums.SuspectStatus;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "suspects")
public class Suspect {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nationalId;
    private String firstName;
    private String lastName;
    private String alias;

    private LocalDate dateOfBirth;
    private String gender;
    private String address;
    private String phone;

    @Enumerated(EnumType.STRING)
    private SuspectStatus status;

    @ManyToMany(mappedBy = "suspects")
    private List<Case> cases;
}
