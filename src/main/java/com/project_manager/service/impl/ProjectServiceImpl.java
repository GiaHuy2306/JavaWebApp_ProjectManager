package com.project_manager.service.impl;

import com.project_manager.model.entity.Project;
import com.project_manager.repository.ProjectRepository;
import com.project_manager.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class ProjectServiceImpl implements ProjectService {

    @Autowired
    private ProjectRepository repository;

    @Override
    public Page<Project> getAll(String keyword, Pageable pageable) {
        if (keyword != null && !keyword.isEmpty()) {
            return repository.search(keyword, pageable);
        }
        return repository.findAll(pageable);
    }

    @Override
    public Project findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Project save(Project project) {
        return repository.save(project);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
