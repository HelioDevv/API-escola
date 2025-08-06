package com.escoladb.escoladb.records;

import java.util.Set;
import java.util.stream.Collectors;

import com.escoladb.escoladb.entities.Aluno;

public record AlunoDTO(
		Long id,
		String nome,
		String email,
		Set<Long>cursoIds) {
	
	public AlunoDTO(Aluno aluno) {
		this(aluno.getId(),
				aluno.getNome(),
				aluno.getEmail(),
				aluno.getCursos().stream()
				.map(curso -> curso.getId())
                .collect(Collectors.toSet())
       );
	}

}
