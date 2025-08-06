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

import com.escoladb.escoladb.entities.Curso;
import com.escoladb.escoladb.records.CursoDTO;
import com.escoladb.escoladb.services.CursoService;

@RestController
@RequestMapping("/cursos")
public class CursoController {

	private CursoService service;
	
	public CursoController(CursoService service) {
		this.service = service;
	}
	
	@GetMapping
	public ResponseEntity<List<CursoDTO>> findAll(){
		return ResponseEntity.ok(service.findAll());
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<CursoDTO> findById(@PathVariable Long id){
		return ResponseEntity.ok(service.findById(id));
	}
	
	@PostMapping
	public ResponseEntity<CursoDTO> insert(@RequestBody Curso curso){
		CursoDTO created = service.insert(curso);
		URI uri = URI.create("/cursos/" + created.id());
		return ResponseEntity.created(uri).body(created);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<CursoDTO> update(@PathVariable Long id, @RequestBody Curso curso){
		CursoDTO updated = service.update(id, curso);
		return ResponseEntity.ok(updated);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) {
		service.delete(id);
		return ResponseEntity.noContent().build();
	}
	
}
