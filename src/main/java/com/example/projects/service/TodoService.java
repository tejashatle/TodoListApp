package com.example.projects.service;

import java.util.List;
import java.util.Optional;

import com.example.projects.entity.Todo;

public interface TodoService {
	
	public List<Todo> viewTodos();
	
	public Todo createTodo(Todo todo);
	
	public Optional<Todo> getTodoById(int todoId);
	
	public Todo updateTodo(Todo todo);
	
	public void deleteTodo(Todo todo);
	
	public List<Todo> getTodosByBucketId(int bucketId);

}
