package com.example.projects.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.projects.entity.Bucket;
import com.example.projects.service.BucketService;
import com.example.projects.service.TodoService;

@RestController
@RequestMapping("/bucket")
@CrossOrigin(origins = "https://todo-app-springreact.netlify.app")
public class BucketController {
	
	@Autowired
	private BucketService bucketService;
	
	@Autowired
	private TodoService todoService;
	
	@GetMapping("/viewBuckets")
	public List<Bucket> viewBuckets(){
		return bucketService.viewBuckets();
	}

	@PostMapping("/createBucket")
	public ResponseEntity<Bucket> createBucket(@RequestBody Bucket bucket){
		Bucket savedBucket = bucketService.createBucket(bucket);
		if(savedBucket != null) {
			return new ResponseEntity<Bucket>(savedBucket, HttpStatus.OK);
		}
		
		return new ResponseEntity("Bucket addition failed...", HttpStatus.NOT_FOUND);
	}
	
	@PutMapping("/updateBucket/{bucketId}")
	public ResponseEntity<Bucket> updateBucket(@PathVariable("bucketId") int bucketId, @RequestBody Bucket bucket){
		Bucket bucketToUpdate = bucketService.getBucketById(bucketId).orElseThrow();
		if(bucketToUpdate != null) {
			bucketToUpdate.setBucketName(bucket.getBucketName());
			bucketToUpdate.setBucketDescription(bucket.getBucketDescription());
			bucketToUpdate.setCategory(bucket.getCategory());
			
			Bucket updatedBucket = bucketService.updateBucket(bucketToUpdate);
			
			if(updatedBucket != null) {
				return new ResponseEntity<Bucket>(updatedBucket, HttpStatus.OK);
			}else {
				return new ResponseEntity("Bucket updation failed...", HttpStatus.NOT_FOUND);
			}
		}
		
		return new ResponseEntity("Bucket not found...", HttpStatus.NOT_FOUND);
		
	}
	
	@DeleteMapping("/deleteBucket/{bucketId}")
	public String deleteBucket(@PathVariable("bucketId") int bucketId) {
		Bucket bucketToDelete = bucketService.getBucketById(bucketId).orElseThrow();
		if(bucketToDelete != null) {
			bucketService.deleteBucket(bucketToDelete);
			return "Bucket deleted!";
		}else {
			return "Bucket not found";
		}
	}
}
