package com.escoladb.escoladb.controllers;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.escoladb.escoladb.entities.Aluno;
import com.escoladb.escoladb.records.AlunoDTO;
import com.escoladb.escoladb.services.AlunoService;

@RestController
@RequestMapping("/alunos")
public class AlunoController {

	private AlunoService service;
	
	public AlunoController(AlunoService service) {
		this.service = service;
	}
	
	@GetMapping
	public ResponseEntity<List<AlunoDTO>> findAll(){
		return ResponseEntity.ok(service.findAll());
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<AlunoDTO> findById(@PathVariable Long id){
		return ResponseEntity.ok(service.findById(id));
	}
	
	@PostMapping
	public ResponseEntity<AlunoDTO> insert(@RequestBody Aluno aluno){
		AlunoDTO created = service.insert(aluno);
		URI uri = URI.create("/alunos/" + created.id());
		return ResponseEntity.created(uri).body(created);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<AlunoDTO> update(@PathVariable Long id, @RequestBody Aluno aluno){
		AlunoDTO updated = service.update(id, aluno);
		return ResponseEntity.ok(updated);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id){
		service.delete(id);
		return ResponseEntity.noContent().build();
	}
}
