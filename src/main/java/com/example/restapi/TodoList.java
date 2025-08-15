package com.example.restapi;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/app/v1/todos")
public class TodoList {

    List<Todo> todoList = new ArrayList<>();
    @GetMapping("")
    public ResponseEntity<List<Todo>> TodoList(){
        return ResponseEntity.status(HttpStatus.OK).body(todoList);
    }

    @PostMapping("")
    @ResponseStatus(HttpStatus.CREATED)
    public Todo createTodo(@RequestBody Todo todo){
        todoList.add(todo);
        return todo;

    }

    @GetMapping("/{id}")
    public ResponseEntity<Todo> getTodoById(@PathVariable int id){
        for(Todo val : todoList){
            if(val.id == id){
                return ResponseEntity.status(HttpStatus.OK).body(todoList.get(0));
            }
        }

        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTodoById(@PathVariable int id){
        for(Todo val : todoList){
            if(val.id == id){
                todoList.remove(val);
                return ResponseEntity.status(HttpStatus.OK).body("sucessfully Deleted");
            }
        }
        return ResponseEntity.notFound().build();
    }

}
