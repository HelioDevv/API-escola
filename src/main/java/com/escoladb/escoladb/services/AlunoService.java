package com.escoladb.escoladb.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.escoladb.escoladb.entities.Aluno;
import com.escoladb.escoladb.records.AlunoDTO;
import com.escoladb.escoladb.repositories.AlunoRepository;

@Service
public class AlunoService {

	private AlunoRepository repository;
	
	public AlunoService(AlunoRepository repository) {
		this.repository = repository;
	}
	
	public List<AlunoDTO> findAll(){
		List<Aluno> lista = repository.findAll();
		return lista.stream().map(AlunoDTO::new).collect(Collectors.toList());
	}
	
	public AlunoDTO findById(Long id) {
        Aluno aluno = repository.findById(id).orElseThrow(() -> new RuntimeException("Aluno não encontrado"));
        return new AlunoDTO(aluno);
    }
	
	public AlunoDTO insert(Aluno aluno) {
		Aluno saved = repository.save(aluno);
		return new AlunoDTO(saved);
	}
	
	public AlunoDTO update(Long id, Aluno atualizado) {
		Aluno aluno = repository.findById(id)
				.orElseThrow(() -> new RuntimeException("Aluno não encontrado"));
		aluno.setNome(atualizado.getNome());
		aluno.setEmail(atualizado.getEmail());
		aluno.getCursos().clear();
		aluno.getCursos().addAll(atualizado.getCursos());
		Aluno updated = repository.save(aluno);
		return new AlunoDTO(updated);
	}
	
	public void delete(Long id) {
		repository.deleteById(id);
	}
}
