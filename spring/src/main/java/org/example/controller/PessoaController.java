package org.example.controller;

import org.example.repositories.PessoaRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pessoas")
public class PessoaController {
    private PessoaRepository repository;

    public PessoaController(PessoaRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public String getAll() {
        return "List of pessoas";
    }

    @GetMapping("/{id}")
    public String getById(@PathVariable("id") String id) {
        return "Pessoa with id: " + id;
    }

    @PostMapping
    public String create() {
        return "Create pessoa";
    }

    @PutMapping("/{id}")
    public String update(@PathVariable("id") String id) {
        return "Update pessoa with id: " + id;
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable("id") String id) {
        return "Delete pessoa with id: " + id;
    }
}
