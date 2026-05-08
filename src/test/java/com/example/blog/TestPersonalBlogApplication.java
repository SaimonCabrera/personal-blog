package com.example.blog;

import org.springframework.boot.SpringApplication;

public class TestPersonalBlogApplication {

	public static void main(String[] args) {
		SpringApplication.from(PersonalBlogApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
