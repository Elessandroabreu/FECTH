package br.com.judev.farmacia.dto;


import br.com.judev.farmacia.model.Cargo;

public record FuncionarioDto(String nome, String cpf, String email, int salario, Long cargoId) {
}
