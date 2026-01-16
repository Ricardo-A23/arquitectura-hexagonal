package org.curso.spring.arquitecturahexagonal.domain.model;

import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Student {

    /*
    en la capa de dominio solo deben ser simples clases pojos
    no debe tener anotaciones que dependan de algo externo
     */
    private Long id;
    private String firstName;
    private String lastName;
    private Integer age;
    private String address;

    //agregar validaciones del dominio

}
