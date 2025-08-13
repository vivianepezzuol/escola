package com.senai.escola.Interface;

import com.senai.escola.Mondals.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlunoRepository extends JpaRepository <Aluno, Long> {
}
