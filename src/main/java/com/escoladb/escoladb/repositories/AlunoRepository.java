package com.escoladb.escoladb.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.escoladb.escoladb.entities.Aluno;

public interface AlunoRepository extends JpaRepository<Aluno, Long>{

}
