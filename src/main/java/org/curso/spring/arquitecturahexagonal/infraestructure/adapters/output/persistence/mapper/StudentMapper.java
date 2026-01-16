package org.curso.spring.arquitecturahexagonal.infraestructure.adapters.output.persistence.mapper;

import org.curso.spring.arquitecturahexagonal.domain.model.Student;
import org.curso.spring.arquitecturahexagonal.infraestructure.adapters.output.persistence.entity.StudentEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface StudentMapper {

    Student toStudent(StudentEntity entity);
    StudentEntity toStudentEntity(Student entity);

    List<Student> toStudentList(List<StudentEntity> entityList);
}
