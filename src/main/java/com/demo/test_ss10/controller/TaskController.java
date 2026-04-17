package com.demo.test_ss10.controller;

import com.demo.test_ss10.model.dto.TaskItem;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

@Controller
@RequestMapping("/tasks")
public class TaskController {
    private List<TaskItem> tasks = new ArrayList<>();
    public TaskController(){
        tasks.add(new TaskItem("ABC1", "Đi về", LocalDate.now().plusDays(3), "HIGH"));
        tasks.add(new TaskItem("ABC2", "Học ABC", LocalDate.now().plusDays(6), "MEDIUM"));
    }

    @GetMapping
    public String listTasks(Model model) {
        model.addAttribute("tasks", tasks);
        return "task-list";
    }

    @GetMapping("/add")
    public String showForm(Model model) {
        model.addAttribute("taskItem", new TaskItem());
        return "task-form";
    }


    @PostMapping("/add")
    public String saveTask(@Valid @ModelAttribute("taskItem") TaskItem taskItem, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "task-form";
        }
        taskItem.setId("ABC"+(tasks.size()+1));
        tasks.add(taskItem);
        return "redirect:/tasks";
    }
}
