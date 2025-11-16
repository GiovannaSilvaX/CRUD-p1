package org.example.dtos;

import org.example.entities.Pessoa;

public record PessoaRequest(
        String nome,
        String dataNascimento
) {
    public Pessoa toDomain(String id) {
        return new Pessoa(
                id,
                this.nome,
                this.dataNascimento,
                true
        );
    }
}
