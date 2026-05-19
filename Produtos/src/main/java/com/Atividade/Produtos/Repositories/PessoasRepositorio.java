package com.Atividade.Produtos.Repositories;

import com.Atividade.Produtos.Models.PessoasModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PessoasRepositorio extends JpaRepository<PessoasModel, Long> {
}
