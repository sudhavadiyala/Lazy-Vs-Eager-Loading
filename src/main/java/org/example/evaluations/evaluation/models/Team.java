package org.example.evaluations.evaluation.models;

import lombok.Data;

import java.math.BigInteger;
import java.util.List;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToMany;

@Data
@Entity
public class Team {
    @Id
    private BigInteger id;

    @OneToMany(fetch = FetchType.LAZY)
    @MapsId("id")
    private List<Employee> employees;

    private Double budget;

    private String location;
}
