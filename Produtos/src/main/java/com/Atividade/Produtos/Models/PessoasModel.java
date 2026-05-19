package com.Atividade.Produtos.Models;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Table(name = "TB_Pessoas")
@Data
public class PessoasModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String nome;
    @OneToMany
    private List<ProdutosModel> produtos;

}
