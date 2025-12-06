package com.example.projects.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.projects.entity.Todo;
import com.example.projects.service.TodoService;

@RestController
@RequestMapping("/todo")
public class TodoController {
	
	@Autowired
	private TodoService todoService;
	
	@GetMapping("/viewTodos")
	public List<Todo> viewTodos(){
		
		List<Todo> todos = todoService.viewTodos();
		
		return todos;
	}
	
	@PostMapping("/createTodo")
	public ResponseEntity<Todo> addTodo(@RequestBody Todo todo){
		Todo todoResponse = todoService.createTodo(todo);
		if(todoResponse != null)
		{
			return new ResponseEntity<Todo>(todoResponse, HttpStatus.OK);
		}
		return new ResponseEntity("Todo addition failed...", HttpStatus.NOT_FOUND);
	}
	
}
