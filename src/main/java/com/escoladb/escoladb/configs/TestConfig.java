package com.escoladb.escoladb.configs;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.escoladb.escoladb.entities.Aluno;
import com.escoladb.escoladb.entities.Curso;
import com.escoladb.escoladb.entities.Professor;
import com.escoladb.escoladb.repositories.AlunoRepository;
import com.escoladb.escoladb.repositories.CursoRepository;
import com.escoladb.escoladb.repositories.ProfessorRepository;

@Configuration
public class TestConfig implements CommandLineRunner{
	
	@Autowired
	private CursoRepository cursoRepo;
	
	@Autowired
	private ProfessorRepository profRepo;
	
	@Autowired
	private AlunoRepository alunoRepo;

	@Override
	public void run(String... args) throws Exception{
        

            Professor p1 = new Professor(null, "Carlos Silva");
            Professor p2 = new Professor(null, "Ana Souza");
            
            profRepo.saveAll(Arrays.asList(p1, p2));

            Curso c1 = new Curso(null, "Java Web", 40, p1);
            Curso c2 = new Curso(null, "Spring Boot", 60, p1);
            Curso c3 = new Curso(null, "Estrutura de Dados", 30, p2);
            
            cursoRepo.saveAll(Arrays.asList(c1, c2, c3));
            
            Aluno a1 = new Aluno(null, "João Pedro", "joao@email.com");
            Aluno a2 = new Aluno(null, "Maria Clara", "maria@email.com");
            
            a1.getCursos().add(c1);
            a1.getCursos().add(c2);
            a2.getCursos().add(c2);
            a2.getCursos().add(c3);
            
            alunoRepo.saveAll(Arrays.asList(a1, a2));
        };
    }


