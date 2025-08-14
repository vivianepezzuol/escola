package com.senai.escola.controller;

import com.senai.escola.Mondals.Aluno;
import com.senai.escola.Service.AlunoService;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping ("/alunos")
public class AlunoController {
    private final AlunoService alunoservice;

    public AlunoController(AlunoService alunoservice) {
        this.alunoservice = alunoservice;
    }


    @GetMapping
    public Aluno salvar(@RequestBody Aluno aluno){
     return alunoservice.salvarnovoAluno(aluno);
    }


    @DeleteMapping
    public void excluirAluno(Long id){
    alunoservice.deletarAluno(id);
    }

    @GetMapping("/{id}")
    public Aluno buscaAlunoPorId(@PathVariable Long id){
     return alunoservice.buscarAlunoId(id);
    }
}