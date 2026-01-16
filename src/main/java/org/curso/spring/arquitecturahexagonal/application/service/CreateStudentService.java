package org.curso.spring.arquitecturahexagonal.application.service;

import lombok.RequiredArgsConstructor;
import org.curso.spring.arquitecturahexagonal.application.ports.input.CreateStudentUseCase;
import org.curso.spring.arquitecturahexagonal.application.ports.output.StudentRepositoryPort;
import org.curso.spring.arquitecturahexagonal.domain.model.Student;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateStudentService implements CreateStudentUseCase {

    private final StudentRepositoryPort repositoryPort;

    //en esta se agrega logica de negocio
    @Override
    public Student create(Student student) {
        return repositoryPort.save(student);
    }



}
