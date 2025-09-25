package com.example.demo;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/todo")
@Slf4j
public class TodoController {
    @Autowired
    private TodoService todoService;

@GetMapping("/get")
    String getTodo(){
        return"todo";
    }

    //path variable
    @GetMapping("getTodo/{id}")
    ResponseEntity<Todo> getTodoById(@PathVariable Long id){
    try {
        Todo createTodo=todoService.getTodoById(id);

        return new ResponseEntity<>(createTodo,HttpStatus.OK);
    }catch (RuntimeException exception){
        log.info("error");
        log.warn("not necesayr");
        log.error("",exception);
        return new ResponseEntity<>(null,HttpStatus.NOT_FOUND);
    }

    }


    @GetMapping("getAll")
    ResponseEntity<List<Todo>> getAllTodo(){
        try {
            List<Todo> getAllTodo=todoService.getAllTodo();

            return new ResponseEntity<>(getAllTodo,HttpStatus.OK);
        }catch (RuntimeException exception){
            return new ResponseEntity<>(null,HttpStatus.NOT_FOUND);
        }

    }

    @GetMapping("getPage")
    ResponseEntity<Page<Todo>> getAllTodoPage(int page,int size){
        try {
            Page<Todo> getAllTodo=todoService.getAllTodoPages(page,size);

            return new ResponseEntity<>(getAllTodo,HttpStatus.OK);
        }catch (RuntimeException exception){
            return new ResponseEntity<>(null,HttpStatus.NOT_FOUND);
        }

    }

    //RequestParam variable
    @PostMapping("")
    String getTodoByParam(@RequestParam("toId") long id){
        return"todo with Id" + id;
    }
//    //RequestParam variable
//    @GetMapping("")
//    String createUserId(@RequestParam String username ,@RequestParam String password){
//        return"Username created :" + username +" "+password;
//    }

    //RequestParam variable
    @PostMapping("/create")
    ResponseEntity<Todo>    createtodo(@RequestBody Todo todo) {
        return new ResponseEntity<>(todoService.createtodo(todo), HttpStatus.CREATED);
    }

    @PutMapping
ResponseEntity<Todo> updateById(@RequestBody Todo todo){
        return new ResponseEntity<>(todoService.updatetodo(todo),HttpStatus.OK);
    }

    @DeleteMapping("delete/{id}")
    void deleteById(@PathVariable long id){

         todoService.deleteTodoByid(id);
    }
}
