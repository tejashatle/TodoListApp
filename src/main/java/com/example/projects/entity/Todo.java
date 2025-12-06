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
	private String isCompleted;
	
	@Column(columnDefinition = "DATETIME")
	private Date dueDate = new Date();
	private String priority;
	private long bucketId;
	
	
	public Todo() {
		super();
	}


	public Todo(int todoId, String todoTitle, String todoDescription, String isCompleted, Date dueDate,
			String priority, long bucketId) {
		super();
		this.todoId = todoId;
		this.todoTitle = todoTitle;
		this.todoDescription = todoDescription;
		this.isCompleted = isCompleted;
		this.dueDate = dueDate;
		this.priority = priority;
		this.bucketId = bucketId;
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


	public String getIsCompleted() {
		return isCompleted;
	}


	public void setIsCompleted(String isCompleted) {
		this.isCompleted = isCompleted;
	}


	public void setTodoTitle(String todoTitle) {
		this.todoTitle = todoTitle;
	}


	public String getTodoTitle() {
		return todoTitle;
	}


	public Date getDueDate() {
		return dueDate;
	}


	public void setDueDate(Date dueDate) {
		this.dueDate = dueDate;
	}


	public String getPriority() {
		return priority;
	}


	public void setPriority(String priority) {
		this.priority = priority;
	}


	public long getBucketId() {
		return bucketId;
	}


	public void setBucketId(long bucketId) {
		this.bucketId = bucketId;
	}


	@Override
	public String toString() {
		return "Todo [todoId=" + todoId + ", todoTitle=" + todoTitle + ", todoDescription=" + todoDescription
				+ ", isCompleted=" + isCompleted + ", dueDate=" + dueDate + ", priority=" + priority + ", bucketId="
				+ bucketId + "]";
	}
	
	
	
	

}
