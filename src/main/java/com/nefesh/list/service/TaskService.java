package com.nefesh.list.service;

import com.nefesh.list.model.Task;
import com.nefesh.list.repository.TasksRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TasksRepository repository;

    public TaskService(TasksRepository repository) {
        this.repository = repository;
    }

    public List<Task> listarTodas() {
        return repository.findAll();
    }

    public Task criar(Task tarefa) {
        return repository.save(tarefa);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}

//Controller chama:
//        service.criar(tarefa)
//        ↓
//Service chama:
//        repository.save(tarefa)
//            ↓
//H2 executa:
//INSERT INTO tarefas...
//        ↓
//Retorna tarefa com id gerado
//            ↓
//Service retorna tarefa pro Controller
//        ↓
//Controller manda JSON pro cliente