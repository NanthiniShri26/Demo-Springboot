package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {
    @Autowired
    private TodoRepository todoRepo;


    public Todo createtodo (Todo todo){

        return todoRepo.save(todo);//create and update
    }
    public List<Todo> getAllTodo(){

        return todoRepo.findAll();
    }

    public Page<Todo> getAllTodoPages(int page, int size){
        Pageable pageable= PageRequest.of(page,size);

        return todoRepo.findAll(pageable);
    }

    public Todo getTodoById(Long id){
        return todoRepo.findById(id).orElseThrow(()->new RuntimeException("Todo not found"));
    }

    public Todo updatetodo (Todo todo){
        return todoRepo.save(todo);
    }

    public void deleteTodoByid (Long id){
         todoRepo.delete(getTodoById(id));
    }
    public void deleteTodo (Todo todo){
        todoRepo.delete(todo);
    }
}
