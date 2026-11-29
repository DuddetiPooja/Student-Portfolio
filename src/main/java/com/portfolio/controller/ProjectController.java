
package com.portfolio.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.portfolio.model.MyProjects;
import com.portfolio.repo.ProjectsRepo;

@Controller
public class ProjectController {

    @Autowired
    ProjectsRepo repo;

    // Display Home Page
    @GetMapping("/")
    public String welcome(Model model) {

        List<MyProjects> projects = repo.findAll();

        model.addAttribute("wprojects", projects);

        return "welcome";
    }

    // Open Add Project Page
    @GetMapping("/addproject")
    public String addProject() {

        return "addProject";
    }

    // Insert New Project
    @PostMapping("/insert")
    public String insertProject(@ModelAttribute MyProjects project) {

        repo.save(project);

        return "redirect:/success";
    }

    // Success Page
    @GetMapping("/success")
    public String success() {

        return "success";
    }
 // Update Success Page
    @GetMapping("/updateSuccess")
    public String updateSuccess() {

        return "updateSuccess";
    }

    // Display All Projects
    @GetMapping("/read")
    public String readProjects(Model model) {

        List<MyProjects> projects = repo.findAll();

        model.addAttribute("wprojects", projects);

        return "displayAll";
    }

    // Delete Project
    @GetMapping("/delete/{id}")
    public String deleteProject(@PathVariable int id) {

        repo.deleteById(id);

        return "redirect:/read";
    }

    // Open Edit Project Page
    @GetMapping("/edit/{id}")
    public String editProject(@PathVariable int id, Model model) {

        MyProjects project = repo.findById(id).orElse(null);

        if (project == null) {
            return "redirect:/read";
        }

        model.addAttribute("project", project);

        return "editProject";
    }

    // Update Project
    @PostMapping("/update/{id}")
    public String updateProject(@PathVariable int id,
                                @ModelAttribute MyProjects project) {

        System.out.println("Update method called!");
        System.out.println("Project ID: " + id);
        System.out.println("Project Name: " + project.getProjectName());
        System.out.println("Technology: " + project.getTechnology());
        System.out.println("Description: " + project.getDescription());

        MyProjects existingProject = repo.findById(id).orElse(null);

        if (existingProject == null) {
            return "redirect:/read";
        }

        existingProject.setProjectName(project.getProjectName());
        existingProject.setTechnology(project.getTechnology());
        existingProject.setDescription(project.getDescription());

        repo.save(existingProject);

        System.out.println("Project updated successfully!");

        return "redirect:/updateSuccess";
    }

}
