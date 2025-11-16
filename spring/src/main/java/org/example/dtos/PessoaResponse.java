package org.example.dtos;

import org.example.entities.Pessoa;

public record PessoaResponse(
        String id,
        String nome,
        String dataNascimento,
        boolean ativo
) {
    public static Pessoa toDomain(PessoaResponse pessoaResponse) {
        return new Pessoa(
                pessoaResponse.id(),
                pessoaResponse.nome(),
                pessoaResponse.dataNascimento(),
                pessoaResponse.ativo()
        );
    }

    public static PessoaResponse fromDomain(Pessoa pessoa) {
        return new PessoaResponse(
                pessoa.id(),
                pessoa.nome(),
                pessoa.dataNascimento(),
                pessoa.ativo()
        );
    }
}
