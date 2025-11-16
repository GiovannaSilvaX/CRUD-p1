package org.example.repository;


import org.example.entities.Pessoa;
import org.example.repositories.PessoaRepository;
import org.example.repository.mongo.PessoaMongo;
import org.example.repository.mongo.PessoaRepositoryMongo;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class PessoaRepositoryImpl implements PessoaRepository {
    private PessoaRepositoryMongo pessoaRepositoryMongo;

    public PessoaRepositoryImpl(PessoaRepositoryMongo pessoaRepositoryMongo) {
        this.pessoaRepositoryMongo = pessoaRepositoryMongo;
    }

    @Override
    public Optional<Pessoa> findById(String id) {
        return pessoaRepositoryMongo.findByIdAndAtivoTrue(id).map(PessoaMongo::toDomain);
    }

    @Override
    public List<Pessoa> findPaginated(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return pessoaRepositoryMongo.findAllByAtivoTrue(pageable).map(PessoaMongo::toDomain).toList();
    }

    @Override
    public Pessoa save(Pessoa pessoa) {
        PessoaMongo pessoaMongo = PessoaMongo.fromDomain(pessoa);
        PessoaMongo savedPessoaMongo = pessoaRepositoryMongo.save(pessoaMongo);
        return PessoaMongo.toDomain(savedPessoaMongo);
    }

    @Override
    public boolean deleteById(String id) {
        Optional<Pessoa> pessoa = this.findById(id);
        if (pessoa.isPresent()) {
            Pessoa pessoaToDelete = pessoa.get();
            Pessoa pessoaInativo = new Pessoa(
                    pessoaToDelete.id(),
                    pessoaToDelete.nome(),
                    pessoaToDelete.dataNascimento(),
                    false
            );
            this.save(pessoaInativo);
            return true;
        } else {
            return false;
        }
    }
}
