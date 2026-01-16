package org.curso.spring.arquitecturahexagonal.infraestructure.adapters.output.persistence.repository;


import org.curso.spring.arquitecturahexagonal.infraestructure.adapters.output.persistence.entity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<StudentEntity, Long> {
}
