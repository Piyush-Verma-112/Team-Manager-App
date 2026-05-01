package com.taskmanager.teammanager.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.taskmanager.teammanager.model.Project;
import com.taskmanager.teammanager.model.Task;
import com.taskmanager.teammanager.model.User;
import com.taskmanager.teammanager.repository.ProjectRepository;
import com.taskmanager.teammanager.repository.TaskRepository;
import com.taskmanager.teammanager.repository.UserRepository;

@Controller
public class TaskController {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/tasks")
    public String getTasks(Model model, Principal principal) {

        User user = userRepository.findByEmail(principal.getName());

        List<Task> tasks;

        if (user.getRole().name().equals("ADMIN")) {
            tasks = taskRepository.findAll(); // 🔥 ADMIN SEES ALL
        } else {
            tasks = taskRepository.findByAssignedTo(user); // MEMBER ONLY OWN TASKS
        }

        model.addAttribute("tasks", tasks);
        model.addAttribute("projects", projectRepository.findAll());

        return "tasks";
    }

    @PostMapping("/tasks")
    public String createTask(@RequestParam String title,
            @RequestParam Long projectId,
            java.security.Principal principal) {

        Task task = new Task();
        task.setTitle(title);
        task.setStatus("TODO");

        Project project = projectRepository.findById(projectId).orElse(null);
        task.setProject(project);

        User user = userRepository.findByEmail(principal.getName());
        task.setAssignedTo(user);

        taskRepository.save(task);

        return "redirect:/tasks";
    }

    @GetMapping("/tasks/updateStatus/{id}")
    public String updateStatus(@PathVariable Long id,
            @RequestParam String status) {

        System.out.println("🔥 Incoming status: " + status);
        Task task = taskRepository.findById(id).orElse(null);

        if (task != null) {
            task.setStatus(status);
            taskRepository.save(task);
        }

        return "redirect:/tasks";
    }
}