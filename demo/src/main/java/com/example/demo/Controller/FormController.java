package com.example.demo.controller;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;


@Controller
public class FormController {
    private List<User> userList = new ArrayList<>();

    @GetMapping("/")
    public String showForm(Model model) {
        model.addAttribute("user", new User());
        return "form";
    }

    // @PostMapping("/submit")
    // public String handleForm(@ModelAttribute("user") User user, Model model) {
    //     model.addAttribute("user", user);
    //     return "result";
    // }
    @PostMapping("/submit")
public String submitForm(@ModelAttribute User user, Model model) {
    userList.add(user); // store user in list
    model.addAttribute("user", user);
    return "result";
}

@GetMapping("/all")
public String viewAll(Model model) {
    model.addAttribute("users", userList);
    return "all-users";
}
@PostMapping("/delete/{id}")
public String deleteUser(@PathVariable Long id) {
    userList.removeIf(u -> u.getId() == id);
    return "redirect:/all";
}

}

