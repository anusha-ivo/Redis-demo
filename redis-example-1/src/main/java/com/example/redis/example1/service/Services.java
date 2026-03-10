package com.example.redis.example1.service;

import com.example.redis.example1.dto.User;
import com.example.redis.example1.repository.Repo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class Services {
    @Autowired
    Repo r;
    public User save(User u){
        r.save(u);
        return u;
    }
    @Cacheable(value = "user",key="#id")
    public User get(int id){
        System.out.println("fetching repo");
       return r.findById(id).orElse(null);

    }
    @CacheEvict(value = "user" ,key="#id")
    public User dlt(int id){
        System.out.println("fetching repo");
        User u= r.findById(id).orElse(null);
       r.deleteById(id);
        return u;

    }
    public  Iterable<User> allu(){
          return r.findAll();

    }


}
