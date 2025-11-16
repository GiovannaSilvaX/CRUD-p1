package org.example.entities;

public record Pessoa(
        String id,
        String nome,
        String dataNascimento,
        boolean ativo
) {
}
