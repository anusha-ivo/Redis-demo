package com.example.redis.example1.repository;

import com.example.redis.example1.dto.User;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Repo extends CrudRepository<User,Integer> {
}
