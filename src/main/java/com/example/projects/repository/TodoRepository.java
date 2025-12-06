package com.example.projects.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.projects.entity.Todo;

public interface TodoRepository extends JpaRepository<Todo, Integer> {

}
