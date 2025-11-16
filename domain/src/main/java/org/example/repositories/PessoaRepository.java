package org.example.repositories;

import org.example.entities.Pessoa;

import java.util.List;
import java.util.Optional;

public interface PessoaRepository {
    Optional<Pessoa> findById(String id);
    List<Pessoa> findPaginated(int page, int size);
    Pessoa save(Pessoa pessoa);
    boolean deleteById(String id);
}
