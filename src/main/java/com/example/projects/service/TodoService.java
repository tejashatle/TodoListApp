package com.example.projects.service;

import java.util.List;

import com.example.projects.entity.Todo;

public interface TodoService {
	
	public List<Todo> viewTodos();
	
	public Todo createTodo(Todo todo);

}
