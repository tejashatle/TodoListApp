package com.example.projects.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.projects.entity.Bucket;
import com.example.projects.repository.BucketRepository;

@Service
public class BucketServiceImpl implements BucketService{

	@Autowired
	private BucketRepository bucketRepository;
	
	
	@Override
	public List<Bucket> viewBuckets() {
		return bucketRepository.findAll();
	}


	@Override
	public Bucket createBucket(Bucket bucket) {
		bucketRepository.save(bucket);
		return bucket;
	}


	@Override
	public Optional<Bucket> getBucketById(int bucketId) {
		return bucketRepository.findById(bucketId);
	}


	@Override
	public Bucket updateBucket(Bucket bucket) {
		return bucketRepository.save(bucket);
	}


	@Override
	public Bucket deleteBucket(Bucket bucket) {
		bucketRepository.delete(bucket);
		return bucket;
	}
	
	

}
