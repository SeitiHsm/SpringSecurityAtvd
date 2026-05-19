package com.Atividade.Produtos.Controllers;

import com.Atividade.Produtos.Models.PessoasModel;
import com.Atividade.Produtos.Services.PessoasServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/pessoas")
public class PessoaControle {

    @Autowired
    private PessoasServices pessoasServices;

    @GetMapping
    public List<PessoasModel> findAll(){
        return  pessoasServices.findAll();
    }
    @PostMapping
    public PessoasModel criarPessoa(@RequestBody PessoasModel pessoaModel) {
        return pessoasServices.criarPessoa(pessoaModel);
    }
}
