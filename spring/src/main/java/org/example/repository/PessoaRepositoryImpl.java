package org.example.repository;


import org.example.entities.Pessoa;
import org.example.repositories.PessoaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class PessoaRepositoryImpl implements PessoaRepository {
    @Override
    public Optional<Pessoa> findById(String id) {
        return Optional.empty();
    }

    @Override
    public List<Pessoa> findPaginated(int page, int size) {
        return List.of();
    }

    @Override
    public Pessoa save(Pessoa pessoa) {
        return null;
    }

    @Override
    public void deleteById(String id) {

    }
}
