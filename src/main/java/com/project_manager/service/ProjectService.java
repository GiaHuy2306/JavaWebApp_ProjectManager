package com.project_manager.service;

import com.project_manager.model.entity.Project;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProjectService {
    Page<Project> getAll(String keyword, Pageable pageable);
    Project findById(Long id);
    Project save(Project project);
    void delete(Long id);
}
