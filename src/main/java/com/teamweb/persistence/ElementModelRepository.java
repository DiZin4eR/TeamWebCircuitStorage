package com.teamweb.persistence;

import com.teamweb.domain.ElementModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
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

    List<ElementModel> findAllByOrderByCreatedAtDesc();

    @Query("""
    SELECT model FROM ElementModel model
    WHERE lower(model.name) LIKE %:query%
       OR lower(model.model) LIKE %:query%
       OR lower(model.category) LIKE %:query%
    """)
    List<ElementModel> search(@Param("query") String query);
}
