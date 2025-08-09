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

import com.escoladb.escoladb.entities.Professor;
import com.escoladb.escoladb.services.ProfessorService;
import com.seuprojeto.dto.ProfessorDTO;

@RestController
@RequestMapping("/professores")
public class ProfessorController {

	private ProfessorService service;
	
	public ProfessorController(ProfessorService service) {
		this.service = service;
	}
	
	@GetMapping
	public ResponseEntity<List<ProfessorDTO>> findAll(){
		return ResponseEntity.ok(service.findAll());
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ProfessorDTO> findById(@PathVariable Long id){
		return ResponseEntity.ok(service.findById(id));
	}
	
	@PostMapping
	public ResponseEntity<ProfessorDTO> insert(@RequestBody Professor professor){
		ProfessorDTO dto = service.insert(professor);
		URI uri = URI.create("/professores/" + dto.id());
		return ResponseEntity.created(uri).body(dto);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<ProfessorDTO> update(@PathVariable Long id, @RequestBody Professor professor){
		return ResponseEntity.ok(service.update(id, professor));
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id){
		service.delete(id);
		return ResponseEntity.noContent().build();
	}
}
