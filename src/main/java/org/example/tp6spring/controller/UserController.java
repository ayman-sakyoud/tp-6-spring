package org.example.tp6spring.controller;

import org.springframework.ui.Model;
import org.example.tp6spring.entities.User;
import org.example.tp6spring.inter.UserRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
public class UserController {

    @Autowired
    private UserRepository repo;

    @GetMapping("/signup")
    public String loadRegistration(User u) {
        return "add-user";
    }

    @PostMapping("/adduser")
    public String register(@Valid User u, BindingResult binding, Model m) {
        if (binding.hasErrors()) {
            return "add-user";
        }
        repo.save(u);
        return refreshUserList(m);
    }

    @GetMapping("/edit/{id}")
    public String prepareEdit(@PathVariable("id") long primaryKey, Model m) {
        Optional<User> optionalUser = repo.findById(primaryKey);

        if (optionalUser.isEmpty()) {
            throw new IllegalArgumentException("ID introuvable : " + primaryKey);
        }

        m.addAttribute("user", optionalUser.get());
        return "update-user";
    }

    @PostMapping("/update/{id}")
    public String performUpdate(@PathVariable("id") long id, @Valid User u, BindingResult binding, Model m) {
        if (binding.hasErrors()) {
            u.setId(id);
            return "update-user";
        }
        repo.save(u);
        return refreshUserList(m);
    }

    @GetMapping("/delete/{id}")
    public String remove(@PathVariable("id") long id, Model m) {
        repo.deleteById(id);
        return refreshUserList(m);
    }
    private String refreshUserList(Model m) {
        m.addAttribute("users", repo.findAll());
        return "index";
    }
}