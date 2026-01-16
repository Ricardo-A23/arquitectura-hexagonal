package org.curso.spring.arquitecturahexagonal.application.service;

import lombok.RequiredArgsConstructor;
import org.curso.spring.arquitecturahexagonal.application.ports.input.UpdateStudentUseCase;
import org.curso.spring.arquitecturahexagonal.application.ports.output.StudentRepositoryPort;
import org.curso.spring.arquitecturahexagonal.domain.exception.StudentNotFoundException;
import org.curso.spring.arquitecturahexagonal.domain.model.Student;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UpdateStudentService implements UpdateStudentUseCase {

    private final StudentRepositoryPort repositoryPort;

    @Override
    public Student update(Long id, Student student) {
        return repositoryPort.findById(id).
                map(newStudent -> {
                    newStudent.setFirstName(student.getFirstName());
                    newStudent.setLastName(student.getLastName());
                    newStudent.setAddress(student.getAddress());
                    newStudent.setAge(student.getAge());
                    return repositoryPort.save(newStudent);
                }).orElseThrow();
    }
}
