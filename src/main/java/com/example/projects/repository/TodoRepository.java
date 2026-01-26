package com.example.projects.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.projects.entity.Todo;

public interface TodoRepository extends JpaRepository<Todo, Integer> {
	
	List<Todo> findByTodoBucketId(int bucketId);
}
