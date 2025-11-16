package org.example.repository.mongo;

import org.example.entities.Pessoa;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "pessoas")
public record PessoaMongo(
        @Id
        String id,
        String nome,
        String dataNascimento,
        boolean ativo
) {
    public static PessoaMongo fromDomain(Pessoa pessoa) {
        return new PessoaMongo(
                pessoa.id(),
                pessoa.nome(),
                pessoa.dataNascimento(),
                pessoa.ativo()
        );
    }

    public static Pessoa toDomain(PessoaMongo pessoaMongo) {
        return new Pessoa(
                pessoaMongo.id(),
                pessoaMongo.nome(),
                pessoaMongo.dataNascimento(),
                pessoaMongo.ativo()
        );
    }
}
