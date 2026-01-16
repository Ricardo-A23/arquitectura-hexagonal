package org.curso.spring.arquitecturahexagonal.infraestructure.adapters.output.persistence;

import lombok.RequiredArgsConstructor;
import org.curso.spring.arquitecturahexagonal.application.ports.output.StudentRepositoryPort;
import org.curso.spring.arquitecturahexagonal.domain.model.Student;
import org.curso.spring.arquitecturahexagonal.infraestructure.adapters.output.persistence.mapper.StudentMapper;
import org.curso.spring.arquitecturahexagonal.infraestructure.adapters.output.persistence.repository.StudentRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class StudentRepositoryAdapter implements StudentRepositoryPort {

    private final StudentRepository  studentRepository;
    private final StudentMapper mapper;

    @Override
    public Optional<Student> findById(Long id) {
        return studentRepository.findById(id).
                map(mapper::toStudent);
    }

    @Override
    public List<Student> findAll() {
        return mapper.toStudentList(studentRepository.findAll());
    }

    @Override
    public Student save(Student student) {
        return mapper.toStudent(studentRepository.save(mapper.toStudentEntity(student)));
    }

    @Override
    public void deleteById(Long id) {
        studentRepository.deleteById(id);
    }
}

