package com.example.redis.example1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class RedisExample1Application {

	public static void main(String[] args) {
		SpringApplication.run(RedisExample1Application.class, args);
	}

}
