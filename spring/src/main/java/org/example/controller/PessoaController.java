package org.example.controller;

import jakarta.validation.Valid;
import org.example.dtos.PessoaRequest;
import org.example.dtos.PessoaResponse;
import org.example.errors.PessoaNotFoundException;
import org.example.repositories.PessoaRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/pessoas")
public class PessoaController {
    private PessoaRepository repository;

    public PessoaController(PessoaRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<PessoaResponse> getAll(@RequestParam(value = "page", defaultValue = "0") int page,
                                       @RequestParam(value = "size", defaultValue = "10") int size) {
        return repository.findPaginated(page, size).stream()
                .map(PessoaResponse::fromDomain)
                .toList();
    }

    @GetMapping("/{id}")
    public PessoaResponse getById(@PathVariable("id") String id) {
        return repository.findById(id)
                .map(PessoaResponse::fromDomain)
                .orElseThrow(() -> new PessoaNotFoundException("Pessoa not found with id: " + id));
    }

    @PostMapping
    public PessoaResponse create(@Valid @RequestBody PessoaRequest pessoaRequest) {
        var pessoa = pessoaRequest.toDomain(UUID.randomUUID().toString());
        var savedPessoa = repository.save(pessoa);
        return PessoaResponse.fromDomain(savedPessoa);
    }

    @PutMapping("/{id}")
    public PessoaResponse update(@PathVariable("id") String id, @Valid @RequestBody PessoaRequest pessoaRequest) {
        var pessoaToUpdate = repository.findById(id)
                .orElseThrow(() -> new PessoaNotFoundException("Pessoa not found with id: " + id));
        var updatedPessoa = pessoaRequest.toDomain(pessoaToUpdate.id());
        return PessoaResponse.fromDomain(repository.save(updatedPessoa));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") String id) {
        if(!repository.deleteById(id)) {
            throw new PessoaNotFoundException("Pessoa not found with id: " + id);
        }
    }
}
