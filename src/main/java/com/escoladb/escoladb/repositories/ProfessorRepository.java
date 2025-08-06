package com.escoladb.escoladb.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.escoladb.escoladb.entities.Professor;

public interface ProfessorRepository extends JpaRepository<Professor, Long>{

}
