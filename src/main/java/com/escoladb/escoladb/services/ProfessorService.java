package com.escoladb.escoladb.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.escoladb.escoladb.entities.Professor;
import com.escoladb.escoladb.repositories.ProfessorRepository;
import com.seuprojeto.dto.ProfessorDTO;

@Service
public class ProfessorService {

	private ProfessorRepository repository;
	
	public ProfessorService(ProfessorRepository repository) {
		this.repository = repository;
	}
	
	@Transactional(readOnly = true)
	public List<ProfessorDTO> findAll(){
		return repository.findAll()
				.stream()
				.map(ProfessorDTO::new)
				.collect(Collectors.toList());
	}
	
	@Transactional(readOnly = true)
	public ProfessorDTO findById(Long id) {
		Professor professor = repository.findById(id)
				.orElseThrow(() -> new RuntimeException("Professor não encontrado"));
		return new ProfessorDTO(professor);
	}
	
	@Transactional
	public ProfessorDTO insert(Professor professor) {
		Professor saved = repository.save(professor);
		return new ProfessorDTO(saved);
	}
	
	@Transactional
	public ProfessorDTO update(Long id, Professor professorAtualizado) {
		Professor professor = repository.findById(id)
				.orElseThrow(() -> new RuntimeException("Professor não encontrado"));
		professor.setNome(professorAtualizado.getNome());
		professor.setCursos(professorAtualizado.getCursos());
		Professor updated = repository.save(professor);
		return new ProfessorDTO(updated);
	}
	
	public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Professor não encontrado");
        }
        repository.deleteById(id);
    }
}
