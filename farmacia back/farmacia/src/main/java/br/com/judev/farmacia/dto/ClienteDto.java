package br.com.judev.farmacia.dto;

import jakarta.validation.constraints.Pattern;

public record ClienteDto(
        String nome,
        @Pattern(regexp = "\\d{11}")
        String cpf,
        String telefone,
        String email
) {
}
