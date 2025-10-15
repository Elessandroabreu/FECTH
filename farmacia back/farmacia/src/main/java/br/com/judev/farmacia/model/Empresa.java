package br.com.judev.farmacia.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "tb_empresa")
@Data
public class Empresa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nome;
    private String cnpj;
    private String telefone;
    private String endereco;
    private String email;
}
