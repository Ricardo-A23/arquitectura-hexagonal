package org.curso.spring.arquitecturahexagonal.application.service;

import lombok.RequiredArgsConstructor;
import org.curso.spring.arquitecturahexagonal.application.ports.input.GetAllStudentUseCase;
import org.curso.spring.arquitecturahexagonal.application.ports.output.StudentRepositoryPort;
import org.curso.spring.arquitecturahexagonal.domain.model.Student;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetAllStudentService implements GetAllStudentUseCase {

    private final StudentRepositoryPort repositoryPort;

    @Override
    public List<Student> findAll() {
        return repositoryPort.findAll();
    }
}
