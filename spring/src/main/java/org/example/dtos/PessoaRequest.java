package org.example.dtos;

import jakarta.validation.constraints.NotBlank;
import org.example.entities.Pessoa;

public record PessoaRequest(
        @NotBlank(message = "O nome não pode ser vazio")
        String nome,
        @NotBlank(message = "A data de nascimento não pode ser vazia")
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
