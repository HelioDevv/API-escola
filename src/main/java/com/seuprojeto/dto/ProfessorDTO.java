package com.seuprojeto.dto;

import java.util.List;
import java.util.stream.Collectors;

import com.escoladb.escoladb.entities.Professor;
import com.escoladb.escoladb.records.CursoDTO;

public record ProfessorDTO(
        Long id,
        String nome,
        List<CursoDTO> cursos
) {
    public ProfessorDTO(Professor professor) {
        this(
            professor.getId(),
            professor.getNome(),
            professor.getCursos()
                     .stream()
                     .map(CursoDTO::new)
                     .collect(Collectors.toList())
        );
    }
}