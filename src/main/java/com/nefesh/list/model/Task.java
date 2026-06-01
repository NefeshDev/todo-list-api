package com.nefesh.list.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.Generated;

@Data
@Entity
@Table(name = "tarefas")
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    O banco gera o id automaticamente:
//     1, 2, 3, 4...
//     Você não precisa passar o id na hora de criar a tarefa.
    private Long id;
//    Validação. Se alguém tentar criar uma tarefa sem título,
//    a API rejeita automaticamente e devolve a
//    mensagem "Título não pode ser vazio".

    @NotBlank(message = "Título não pode ser vazio")
    private String title;

    private String description;

    private boolean finished = false;

}

