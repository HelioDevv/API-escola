package com.escoladb.escoladb.configs;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.escoladb.escoladb.entities.Curso;
import com.escoladb.escoladb.entities.Professor;
import com.escoladb.escoladb.repositories.CursoRepository;
import com.escoladb.escoladb.repositories.ProfessorRepository;

@Configuration
public class TestConfig {

	@Bean
    CommandLineRunner run(CursoRepository cursoRepo, ProfessorRepository profRepo) {
        return args -> {

            Professor p1 = new Professor(null, "Carlos Silva");
            Professor p2 = new Professor(null, "Ana Souza");
            profRepo.save(p1);
            profRepo.save(p2);

            Curso c1 = new Curso(null, "Java Web", 40, p1);
            Curso c2 = new Curso(null, "Spring Boot", 60, p1);
            Curso c3 = new Curso(null, "Estrutura de Dados", 30, p2);
            cursoRepo.save(c1);
            cursoRepo.save(c2);
            cursoRepo.save(c3);
        };
    }
}

