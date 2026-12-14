package com.lgsoftworks.franchises.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "branch")
@Getter
@NoArgsConstructor
public class Branch {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "franchise_id", nullable = false, updatable = false)
    private Franchise franchise;

    @Setter
    @Column(nullable = false, length = 100)
    private String name;

    public Branch (Franchise franchise, String name) {
        this.franchise = franchise;
        this.name = name;
    }

}
