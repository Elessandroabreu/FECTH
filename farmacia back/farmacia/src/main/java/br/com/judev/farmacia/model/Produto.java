package br.com.judev.farmacia.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Table(name = "tb_produto")
public class Produto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cdProduto")
    private Integer cdProduto;
    @Column(name = "nmProduto")
    private String nmProduto;
    @Column(name = "dsBula")
    private String dsBula;
    @Column(name = "vlProduto")
    private double vlProduto;
}
