package com.example.projects.entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;

@Entity
public class Bucket {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int bucketId;
	private String bucketName;
	private String bucketDescription;
	private String category;
	
	@OneToMany
	@JoinColumn(name="bId", referencedColumnName = "bucketId")
	private List<Todo> todoList;

	public Bucket() {
		super();
	}

	public Bucket(int bucketId, String bucketName, String bucketDescription, String category, List<Todo> todoList) {
		super();
		this.bucketId = bucketId;
		this.bucketName = bucketName;
		this.bucketDescription = bucketDescription;
		this.category = category;
		this.todoList = todoList;
	}

	public int getBucketId() {
		return bucketId;
	}

	public void setBucketId(int bucketId) {
		this.bucketId = bucketId;
	}

	public String getBucketName() {
		return bucketName;
	}

	public void setBucketName(String bucketName) {
		this.bucketName = bucketName;
	}

	public String getBucketDescription() {
		return bucketDescription;
	}

	public void setBucketDescription(String bucketDescription) {
		this.bucketDescription = bucketDescription;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public List<Todo> getTodoList() {
		return todoList;
	}

	public void setTodoList(List<Todo> todoList) {
		this.todoList = todoList;
	}

	@Override
	public String toString() {
		return "Bucket [bucketId=" + bucketId + ", bucketName=" + bucketName + ", bucketDescription="
				+ bucketDescription + ", category=" + category + ", todoList=" + todoList + "]";
	}

	
	
}
