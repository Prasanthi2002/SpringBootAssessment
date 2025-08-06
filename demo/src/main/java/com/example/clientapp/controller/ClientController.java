package com.example.clientapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.clientapp.repository.ClientRepository;

import jakarta.validation.Valid;

import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

import com.example.clientapp.entity.Client;

@Controller
public class ClientController {

    @Autowired
    private ClientRepository repo;

    @GetMapping("/")
    public String viewHomePage(Model model) {
        model.addAttribute("listClients", repo.findAll());
        return "index";
    }

    @GetMapping("/showNewClientForm")
    public String showNewClientForm(Model model) {
        model.addAttribute("client", new Client());
        return "new_client";
    }

    @PostMapping("/saveClient")
    public String saveClient(@Valid @ModelAttribute("client") Client client, BindingResult result) {
        if (result.hasErrors()) {
            return "new_client"; // return to form view
        }
        repo.save(client);
        return "redirect:/";
    }

    


    @GetMapping("/deleteClient/{id}")
    public String deleteClient(@PathVariable(value = "id") long id) {
        repo.deleteById(id);
        return "redirect:/";
    }
}
