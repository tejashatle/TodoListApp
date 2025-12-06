package com.example.projects.service;

import java.util.List;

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

}
