package com.example.projects.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.projects.entity.Todo;
import com.example.projects.repository.TodoRepository;

@Transactional
@Service
public class TodoServiceImpl implements TodoService{

	@Autowired
	private TodoRepository todoRepository;
	
	
	@Override
	public List<Todo> viewTodos() {
		return todoRepository.findAll();
	}


	@Override
	public Todo createTodo(Todo todo) {
		
		todoRepository.save(todo);
		return todo;
	}


	@Override
	public Optional<Todo> getTodoById(int todoId) {
		
		return todoRepository.findById(todoId);
	}


	@Override
	public Todo updateTodo(Todo todo) {
		return todoRepository.save(todo);
	}


	@Override
	public void deleteTodo(Todo todo) {
		todoRepository.delete(todo);
	}
	
	

}
