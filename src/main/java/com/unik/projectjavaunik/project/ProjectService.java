package com.unik.projectjavaunik.project;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ProjectService {

    private final ProjectRepository projectRepository;

    public ProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    @Transactional(readOnly = true)
    public List<Project> findAll() {
        return projectRepository.findAll(Sort.by(Sort.Direction.ASC, "deadline"));
    }

    @Transactional(readOnly = true)
    public Project findById(Long id) {
        return projectRepository.findById(id).orElseThrow(() -> new ProjectNotFoundException(id));
    }

    public Project create(Project project) {
        project.setId(null);
        return projectRepository.save(project);
    }

    public Project update(Long id, Project project) {
        Project existing = findById(id);
        existing.setProjectName(project.getProjectName());
        existing.setManager(project.getManager());
        existing.setDeadline(project.getDeadline());
        return projectRepository.save(existing);
    }

    public void delete(Long id) {
        if (!projectRepository.existsById(id)) {
            throw new ProjectNotFoundException(id);
        }
        projectRepository.deleteById(id);
    }
}
