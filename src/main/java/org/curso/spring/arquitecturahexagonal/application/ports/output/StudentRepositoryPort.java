package org.curso.spring.arquitecturahexagonal.application.ports.output;

import org.curso.spring.arquitecturahexagonal.domain.model.Student;

import java.util.List;
import java.util.Optional;

public interface StudentRepositoryPort {

    //metodos de persistencia de datos

    Optional<Student> findById(Long id);
    List<Student> findAll();
    Student save(Student student);
    void deleteById(Long id);

}
