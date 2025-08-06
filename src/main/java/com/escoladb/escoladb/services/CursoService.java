package com.escoladb.escoladb.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.escoladb.escoladb.entities.Curso;
import com.escoladb.escoladb.records.CursoDTO;
import com.escoladb.escoladb.repositories.CursoRepository;

@Service
public class CursoService {

	@Autowired
	private CursoRepository repository;
	
	public List<CursoDTO> findAll(){
		List<Curso> list = repository.findAll();
		return list.stream()
					.map(CursoDTO::new)
					.collect(Collectors.toList()); 
	}
	
	public CursoDTO findById(Long id) {
		Curso curso = repository.findById(id).orElseThrow(() -> new RuntimeException("Curso não encontrado"));
		return new CursoDTO(curso); 
	}
	
	public CursoDTO insert(Curso curso) {
		Curso saved = repository.save(curso);
		return new CursoDTO(saved);
	}
	
	public CursoDTO update(Long id, Curso cursoAtualizado) {
		Curso curso = repository.findById(id).orElseThrow(() -> new RuntimeException("Curso não encontrado"));
		curso.setNome(cursoAtualizado.getNome());
		curso.setCargaHoraria(cursoAtualizado.getCargaHoraria());
		curso.setProfessor(cursoAtualizado.getProfessor());
		Curso updated = repository.save(curso);
		return new CursoDTO(updated);
	}
	
	public void delete(Long id) {
		repository.deleteById(id);
	}
}
