package br.com.judev.farmacia.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "tb_cliente")
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String cpf;
    private String email;
    private String telefone;

    /*
    Criar uma API de cliente

    id do cliente
    nome do cliente
    cpf do cliente
    telefone do cliente
    email do cliente


    criar uma api de funcionario

    id do funcionario
    nome do funcionario
    cpf do funcionario
    telefone do funcionario
    email do funcionario
    salario do funcionario
    cargo do funcionario
    cargo do funcionario
    codigo do cargo do funcionario
     */
}
