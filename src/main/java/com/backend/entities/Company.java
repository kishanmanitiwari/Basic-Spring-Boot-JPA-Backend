package com.backend.entities;

import com.backend.entities.enums.Industry;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;

@Entity
@Getter
@Setter
public class Company {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column()
    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    private String location;

    @Enumerated(EnumType.STRING)
    private Industry industry;

    @CreationTimestamp
    private LocalDate createdOn;
}