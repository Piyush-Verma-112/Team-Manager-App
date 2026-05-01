package com.taskmanager.teammanager.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.taskmanager.teammanager.model.Task;
import com.taskmanager.teammanager.model.User;
import com.taskmanager.teammanager.repository.TaskRepository;
import com.taskmanager.teammanager.repository.UserRepository;

@Controller
public class DashboardController {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/dashboard")
    public String dashboard(Model model,
            @AuthenticationPrincipal org.springframework.security.core.userdetails.User userDetails) {

        User user = userRepository.findByEmail(userDetails.getUsername());

        long total = 0;
        long completed = 0;
        long pending = 0;

        List<Task> tasks;

        if (user.getRole().name().equals("ADMIN")) {
            tasks = taskRepository.findAll();

            total = taskRepository.count();
            completed = taskRepository.countByStatus("COMPLETED");
            pending = taskRepository.countByStatus("TODO")
                    + taskRepository.countByStatus("IN_PROGRESS");

            System.out.println("TOTAL: " + total);
            System.out.println("COMPLETED: " + completed);
            System.out.println("PENDING: " + pending);

        } else {
            tasks = taskRepository.findByAssignedTo(user);

            total = tasks.size();
            completed = tasks.stream().filter(t -> t.getStatus().equals("COMPLETED")).count();
            pending = tasks.stream().filter(t -> !t.getStatus().equals("COMPLETED")).count();
        }

        model.addAttribute("tasks", tasks);
        model.addAttribute("totalTasks", total);
        model.addAttribute("completedTasks", completed);
        model.addAttribute("pendingTasks", pending);

        return "dashboard";
    }
}