package com.example.projects.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.projects.entity.Bucket;
import com.example.projects.entity.Todo;
import com.example.projects.repository.BucketRepository;
import com.example.projects.repository.TodoRepository;

@Transactional
@Service
public class TodoServiceImpl implements TodoService{

	@Autowired
	private TodoRepository todoRepository;
	
	@Autowired
	private BucketRepository bucketRepository;
	
	public List<Todo> getMappedBucketToTodo(List<Todo> todoList){
		

		List<Bucket> bucketList = bucketRepository.findAll();
		
		for(int i = 0; i<todoList.size(); i++) {
			for(int j = 0; j<bucketList.size();j++) {
				if(todoList.get(i).getTodoBucketId() == bucketList.get(j).getBucketId()) {
					todoList.get(i).setTodoBucketName(bucketList.get(j).getBucketName());
					break;
				}
			}
		}
		
		return todoList;
	}
	
	@Override
	public List<Todo> viewTodos() {
//		List<Todo> todoListToReturn = new ArrayList<Todo>();

		List<Todo> todoList = todoRepository.findAll();
		
		return getMappedBucketToTodo(todoList);
	}
	


	@Override
	public Todo createTodo(Todo todo) {
		
		todoRepository.save(todo);
		List<Todo> savedTodo = new ArrayList<Todo>();
		savedTodo.add(todo);
		List<Todo> todoMappedBucket = getMappedBucketToTodo(savedTodo);
		return todoMappedBucket.get(0);
	}


	@Override
	public Optional<Todo> getTodoById(int todoId) {
		
		return todoRepository.findById(todoId);
	}


	@Override
	public Todo updateTodo(Todo todo) {
		todoRepository.save(todo);
		
		List<Todo> savedTodo = new ArrayList<Todo>();
		savedTodo.add(todo);
		List<Todo> todoMappedBucket = getMappedBucketToTodo(savedTodo);
		
		return todoMappedBucket.get(0);
	}


	@Override
	public void deleteTodo(Todo todo) {
		todoRepository.delete(todo);
	}

	@Override
	public List<Todo> getTodosByBucketId(int bucketId) {
		return todoRepository.findByTodoBucketId(bucketId);
		
	}
	
	

}
