package com.example.redis.example1.controller;

import com.example.redis.example1.dto.User;
import com.example.redis.example1.service.Services;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Provider;

@RestController
public class Controller {
    @Autowired
    Services s;
    @PostMapping("/create")
    public ResponseEntity<User> create(@RequestBody User u){
        s.save(u);
        return ResponseEntity.ok(u);
    }
    @GetMapping("/{id}")
    public ResponseEntity<User> get(@PathVariable int id){
      User u2 =s.get(id);
        return ResponseEntity.ok(u2);
    }

   @DeleteMapping ("/{id}")
    public ResponseEntity<User> dlt(@PathVariable int id){
       User u2=s.dlt(id);
        return ResponseEntity.ok(u2);
    }
    @GetMapping("/all")
    public Iterable<User> all(){

        return  s.allu();

    }
}
