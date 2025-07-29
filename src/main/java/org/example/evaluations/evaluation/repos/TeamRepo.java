package org.example.evaluations.evaluation.repos;

import java.util.Optional;
import java.util.UUID;

import org.example.evaluations.evaluation.models.Team;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TeamRepo extends JpaRepository<Team, Long>{

    //public Optional<Team> findById(UUID id);
}
