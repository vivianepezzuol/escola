package com.senai.escola.Service;

import com.senai.escola.Interface.AlunoRepository;
import com.senai.escola.Mondals.Aluno;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class AlunoService {
    private  final AlunoRepository repository;
    private final AlunoRepository alunoRepository;

    public AlunoService(AlunoRepository repository, AlunoRepository alunoRepository) {
        this.repository = repository;
        this.alunoRepository = alunoRepository;
    }
    
    
    public List<Aluno> buscarAlunos(){ 
        return repository.findAll();
    }


 public Aluno salvarnovoAluno(Aluno aluno){
     return repository.save(aluno);
    }


    public Aluno buscarAlunoId(Long id){
    return repository.findById(id) . orElse(null);
    }


    public void deletarAluno(Long id){
        repository.deleteById(id);
    }

}