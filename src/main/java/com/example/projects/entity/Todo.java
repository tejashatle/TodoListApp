package com.example.projects.entity;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Todo {
	
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private int todoId;
	private String todoTitle;
	private String todoDescription;
	private String todoStatus;
	
	@Column(columnDefinition = "TIMESTAMP")
	private Date todoDueDate = new Date();
	private String todoPriority;
	private long todoBucketId;
	private String todoBucketName;
	
	
	public Todo() {
		super();
	}


	public Todo(int todoId, String todoTitle, String todoDescription, String todoStatus, Date todoDueDate,
			String todoPriority, long todoBucketId, String todoBucketName) {
		super();
		this.todoId = todoId;
		this.todoTitle = todoTitle;
		this.todoDescription = todoDescription;
		this.todoStatus = todoStatus;
		this.todoDueDate = todoDueDate;
		this.todoPriority = todoPriority;
		this.todoBucketId = todoBucketId;
		this.todoBucketName = todoBucketName;
	}


	public long getTodoId() {
		return todoId;
	}


	public void setTodoId(int todoId) {
		this.todoId = todoId;
	}

	public String getTodoDescription() {
		return todoDescription;
	}


	public void setTodoDescription(String todoDescription) {
		this.todoDescription = todoDescription;
	}


	
	public void setTodoTitle(String todoTitle) {
		this.todoTitle = todoTitle;
	}


	public String getTodoTitle() {
		return todoTitle;
	}


	public String getTodoStatus() {
		return todoStatus;
	}


	public void setTodoStatus(String todoStatus) {
		this.todoStatus = todoStatus;
	}


	public Date getTodoDueDate() {
		return todoDueDate;
	}


	public void setTodoDueDate(Date todoDueDate) {
		this.todoDueDate = todoDueDate;
	}


	public String getTodoPriority() {
		return todoPriority;
	}


	public void setTodoPriority(String todoPriority) {
		this.todoPriority = todoPriority;
	}


	public long getTodoBucketId() {
		return todoBucketId;
	}


	public void setTodoBucketId(long todoBucketId) {
		this.todoBucketId = todoBucketId;
	}
	


	public String getTodoBucketName() {
		return todoBucketName;
	}


	public void setTodoBucketName(String todoBucketName) {
		this.todoBucketName = todoBucketName;
	}


	@Override
	public String toString() {
		return "Todo [todoId=" + todoId + ", todoTitle=" + todoTitle + ", todoDescription=" + todoDescription
				+ ", todoStatus=" + todoStatus + ", todoDueDate=" + todoDueDate + ", todoPriority=" + todoPriority
				+ ", todoBucketId=" + todoBucketId + ", todoBucketName=" + todoBucketName + "]";
	}


	
	
	
	
	

}
