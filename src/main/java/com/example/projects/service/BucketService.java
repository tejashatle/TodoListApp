package com.example.projects.service;

import java.util.List;
import java.util.Optional;

import com.example.projects.entity.Bucket;

public interface BucketService {
	
	public List<Bucket> viewBuckets();

	public Bucket createBucket(Bucket bucket);
	
	public Optional<Bucket> getBucketById(int bucketId);
	
	public Bucket updateBucket(Bucket bucket);
	
	public Bucket deleteBucket(Bucket bucket);
}
