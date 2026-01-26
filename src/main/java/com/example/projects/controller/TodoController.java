package com.example.projects.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.projects.entity.Bucket;
import com.example.projects.entity.Todo;
import com.example.projects.service.TodoService;

@RestController
@RequestMapping("/todo")
@CrossOrigin(origins = "https://todo-app-springreact.netlify.app")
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
	
	@PutMapping("/updateTodo/{todoId}")
	public ResponseEntity<Todo> updateTodo(@PathVariable("todoId") int todoId, @RequestBody Todo todo){
		
		Todo todoToUpdate = todoService.getTodoById(todoId).orElseThrow();
		
		if(todoToUpdate != null) {
			todoToUpdate.setTodoTitle(todo.getTodoTitle());
			todoToUpdate.setTodoDescription(todo.getTodoDescription());
			todoToUpdate.setTodoPriority(todo.getTodoPriority());
			todoToUpdate.setTodoStatus(todo.getTodoStatus());
			todoToUpdate.setTodoDueDate(todo.getTodoDueDate());
			todoToUpdate.setTodoBucketId(todo.getTodoBucketId());
	
		
			Todo updatedTodo = todoService.updateTodo(todoToUpdate);
			
			if(updatedTodo == null) {
				return new ResponseEntity("Failed to update todo", HttpStatus.NOT_FOUND);
			}
			
			return new ResponseEntity<Todo>(updatedTodo, HttpStatus.OK);
		}
		return new ResponseEntity("No Such Todo Found!", HttpStatus.NOT_FOUND);
		
		
	}
	
	@DeleteMapping("/deleteTodo/{todoId}")
	public String deleteTodo(@PathVariable("todoId") int todoId){
		Todo todoToDelete = todoService.getTodoById(todoId).orElseThrow();
		if(todoToDelete != null) {
			todoService.deleteTodo(todoToDelete);
			return "Todo deleted!";
		}else {
			return "Todo not found";
		}
		
	}
	
	@PatchMapping("/changeStatus/{todoId}/{status}")
	public ResponseEntity<Todo> changeStatus(@PathVariable("todoId") int todoId, @PathVariable("status") String todoStatus){
		Todo todoToChangeStatus = todoService.getTodoById(todoId).orElseThrow();
		if(todoToChangeStatus != null) {
			todoToChangeStatus.setTodoStatus(todoStatus);
		
			Todo updatedTodo = todoService.updateTodo(todoToChangeStatus);
		
			if(updatedTodo == null) {
				return new ResponseEntity("Failed to update todo", HttpStatus.NOT_FOUND);
			}
		
			return new ResponseEntity<Todo>(updatedTodo, HttpStatus.OK);
		}
		
		return new ResponseEntity("No Such Todo Found!", HttpStatus.NOT_FOUND);
	}
	
	@GetMapping("/viewTodos/{bucketId}")
	public List<Todo> getTodosByBucketId(@PathVariable("bucketId") int bucketId){
		List<Todo> todosByBucketId = todoService.getTodosByBucketId(bucketId);
		
		return todosByBucketId;
	}
}
