package com.Atividade.Produtos.Services;


import com.Atividade.Produtos.Models.PessoasModel;
import com.Atividade.Produtos.Repositories.PessoasRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PessoasServices {

    @Autowired
    PessoasRepositorio pessoasRepositorio;

    public List<PessoasModel> findAll(){
        return pessoasRepositorio.findAll();
    }

    public PessoasModel criarPessoa(PessoasModel pessoasModel){
        return pessoasRepositorio.save(pessoasModel);
    }
}