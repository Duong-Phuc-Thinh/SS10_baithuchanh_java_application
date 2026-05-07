package com.example.ss10_baithuchanh_java_application.controller;

import com.example.ss10_baithuchanh_java_application.model.TaskItem;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Controller
public class TaskController {
    private static final List<TaskItem> tasks = new ArrayList<>();
    private static final List<String> priorities = Arrays.asList("HIGH", "MEDIUM", "LOW");

    static {
        tasks.add(new TaskItem("T001", "Học Spring MVC", LocalDate.now().plusDays(3), "HIGH"));
        tasks.add(new TaskItem("T002", "Làm bài Thymeleaf", LocalDate.now().plusDays(5), "MEDIUM"));
        tasks.add(new TaskItem("T003", "Ôn tập Validation", LocalDate.now().plusDays(7), "LOW"));
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/tasks";
    }

    @GetMapping("/tasks")
    public String showTasks(Model model) {
        model.addAttribute("tasks", tasks);
        return "task-list";
    }

    @GetMapping("/tasks/new")
    public String showForm(Model model) {
        model.addAttribute("taskItem", new TaskItem());
        model.addAttribute("priorities", priorities);
        return "task-form";
    }

    @PostMapping("/tasks")
    public String saveTask(@Valid @ModelAttribute("taskItem") TaskItem taskItem,
                           BindingResult bindingResult,
                           Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("priorities", priorities);
            return "task-form";
        }

        if (taskItem.getId() == null || taskItem.getId().trim().isEmpty()) {
            taskItem.setId("T" + String.format("%03d", tasks.size() + 1));
        }

        tasks.add(taskItem);
        return "redirect:/tasks";
    }
}
