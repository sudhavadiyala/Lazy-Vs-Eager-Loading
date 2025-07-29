package org.example.evaluations.evaluation.models;

import lombok.Data;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToMany;

@Data
@Entity
public class Employee {

    @Id
    private Long id;

    private String name;

    private Double costToCompany;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id")
    @MapsId("team_id")
    private Team team;

    @OneToMany(mappedBy = "employee", fetch = FetchType.EAGER)
    List<IdentityProof> proofs;
}
