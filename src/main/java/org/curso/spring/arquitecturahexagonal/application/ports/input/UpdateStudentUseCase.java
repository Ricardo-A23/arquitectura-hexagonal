package org.curso.spring.arquitecturahexagonal.application.ports.input;

import org.curso.spring.arquitecturahexagonal.domain.model.Student;

public interface UpdateStudentUseCase {

    Student update(Long id, Student student);
}
