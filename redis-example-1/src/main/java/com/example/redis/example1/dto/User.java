package com.example.redis.example1.dto;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;

import java.io.Serializable;

@RedisHash("user")
@Data
public class User implements Serializable {

    String name;
    @Id
    int id;

}
