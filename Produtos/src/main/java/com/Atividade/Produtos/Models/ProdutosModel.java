package com.Atividade.Produtos.Models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "TB_Produtos")
@Data
public class ProdutosModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long Id;
    private String nome;
    private int preco;

}
