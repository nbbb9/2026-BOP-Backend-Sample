package org.bop.api.example;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ExampleRepository extends JpaRepository<Example, UUID> {

    // isDelete가 false인것만 조회
    List<Example> findAllByIsDeleteFalse();

    @Query("""
           SELECT e
           FROM Example e
           WHERE e.id = :inputId
    """)
    Optional<Example> findByExId(@Param("inputId") UUID inputId);

}