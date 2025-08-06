package com.escoladb.escoladb.records;

import com.escoladb.escoladb.entities.Curso;

public record CursoDTO(Long id,
		String nome,
		Integer cargaHoraria,
		Long professor_id) {

	public CursoDTO(Curso entity) {
        this(entity.getId(), entity.getNome(), entity.getCargaHoraria(),
             entity.getProfessor() != null ? entity.getProfessor().getId() : null);
    }
	
}
