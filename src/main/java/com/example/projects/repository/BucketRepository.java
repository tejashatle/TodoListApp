package com.example.projects.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.projects.entity.Bucket;

public interface BucketRepository extends JpaRepository<Bucket, Integer>{

}
