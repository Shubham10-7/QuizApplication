package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
        "spring.datasource.url=jdbc:postgresql://localhost:5432/quiz-db",
        "spring.datasource.username=postgres",
        "spring.datasource.password=Aditya@17022003"
})
class QuizProjApplicationTests {

	@Test
	void contextLoads() {
	}

}
