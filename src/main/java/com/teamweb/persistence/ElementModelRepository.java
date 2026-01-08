package com.teamweb.persistence;

import com.teamweb.domain.ElementModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ElementModelRepository extends JpaRepository<ElementModel, Long> {
    Optional<ElementModel> findByModel(String model);

    List<ElementModel> findByNameContainingIgnoreCaseOrModelContainingIgnoreCase(
            String name,
            String model
    );
}
