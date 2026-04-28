package com.project_manager.repository;

import com.project_manager.model.entity.Project;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProjectRepository extends JpaRepository<Project, Long> {

    @Query("""
        SELECT p FROM Project p
        WHERE LOWER(p.projectName) LIKE LOWER(CONCAT('%', :keyword, '%'))
        OR LOWER(p.client) LIKE LOWER(CONCAT('%', :keyword, '%'))
    """)
    Page<Project> search(@Param("keyword") String keyword, Pageable pageable);
}
