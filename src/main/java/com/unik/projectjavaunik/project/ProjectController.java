package com.unik.projectjavaunik.project;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @GetMapping("/")
    public String redirectToProjects() {
        return "redirect:/projects";
    }

    @GetMapping("/projects")
    public String showProjects(Model model) {
        model.addAttribute("projects", projectService.findAll());
        model.addAttribute("projectForm", new Project());
        return "projects/list";
    }

    @PostMapping("/projects")
    public String createProject(@ModelAttribute("projectForm") @Valid Project project,
                                BindingResult bindingResult,
                                Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("projects", projectService.findAll());
            return "projects/list";
        }
        projectService.create(project);
        return "redirect:/projects";
    }

    @GetMapping("/projects/{id}/edit")
    public String editProject(@PathVariable Long id, Model model) {
        model.addAttribute("project", projectService.findById(id));
        return "projects/edit";
    }

    @PostMapping("/projects/{id}/update")
    public String updateProject(@PathVariable Long id,
                                @ModelAttribute("project") @Valid Project project,
                                BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "projects/edit";
        }
        projectService.update(id, project);
        return "redirect:/projects";
    }

    @PostMapping("/projects/{id}/delete")
    public String deleteProject(@PathVariable Long id) {
        projectService.delete(id);
        return "redirect:/projects";
    }
}
