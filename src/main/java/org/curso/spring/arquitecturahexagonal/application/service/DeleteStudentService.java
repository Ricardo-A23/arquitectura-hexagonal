package org.curso.spring.arquitecturahexagonal.application.service;

import lombok.RequiredArgsConstructor;
import org.curso.spring.arquitecturahexagonal.application.ports.input.DeleteStudentUseCase;
import org.curso.spring.arquitecturahexagonal.application.ports.output.StudentRepositoryPort;
import org.curso.spring.arquitecturahexagonal.domain.exception.StudentNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DeleteStudentService implements DeleteStudentUseCase {

    private final StudentRepositoryPort repositoryPort;
    @Override
    public void deleteStudent(Long id){
        if(repositoryPort.findById(id).isEmpty()){
            throw new StudentNotFoundException();
        }
        repositoryPort.deleteById(id);
    }
}
