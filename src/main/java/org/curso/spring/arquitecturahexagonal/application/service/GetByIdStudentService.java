package org.curso.spring.arquitecturahexagonal.application.service;

import lombok.RequiredArgsConstructor;
import org.curso.spring.arquitecturahexagonal.application.ports.input.GetByIdStudentUseCase;
import org.curso.spring.arquitecturahexagonal.application.ports.output.StudentRepositoryPort;
import org.curso.spring.arquitecturahexagonal.domain.exception.StudentNotFoundException;
import org.curso.spring.arquitecturahexagonal.domain.model.Student;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetByIdStudentService implements GetByIdStudentUseCase {

    private final StudentRepositoryPort repositoryPort;

    @Override
    public Student findById(Long id) {
        return repositoryPort.findById(id).orElseThrow(StudentNotFoundException::new);
    }
}
