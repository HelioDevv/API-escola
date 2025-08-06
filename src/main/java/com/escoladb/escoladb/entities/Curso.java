package com.escoladb.escoladb.entities;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "TB_CURSO")
public class Curso implements Serializable{
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String nome;
	private Integer cargaHoraria;
	
	@ManyToOne
	@JoinColumn(name = "professor_id")
	private Professor professor;
	
	@JsonIgnore
	@ManyToMany(mappedBy = "cursos")
	private Set<Aluno> alunos = new HashSet<>();
	
	public Curso() {}

	public Curso(Long id, String nome, Integer cargaHoraria, Professor professor) {
		super();this.id = id;this.nome = nome;
		this.cargaHoraria = cargaHoraria; this.professor = professor;
	}

	public Long getId() {return id;}

	public void setId(Long id) {this.id = id;}

	public String getNome() {return nome;}

	public void setNome(String nome) {this.nome = nome;}

	public Integer getCargaHoraria() {return cargaHoraria;}

	public void setCargaHoraria(Integer cargaHoraria) {this.cargaHoraria = cargaHoraria;}

	public static long getSerialversionuid() {return serialVersionUID;}
	
	public Professor getProfessor() {return professor;}

	public void setProfessor(Professor professor) {this.professor = professor;}

	public Set<Aluno> getAlunos() {return alunos;}

	@Override
	public int hashCode() {return Objects.hash(id);}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)return true;
		if (obj == null)return false;
		if (getClass() != obj.getClass())
			return false;Curso other = (Curso) obj;
		return Objects.equals(id, other.id);
	}
}	
