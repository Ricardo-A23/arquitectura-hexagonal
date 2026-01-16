package org.curso.spring.arquitecturahexagonal.application.ports.input;

import org.curso.spring.arquitecturahexagonal.domain.model.Student;

import java.util.List;

public interface GetAllStudentUseCase {

    List<Student> findAll();
}
