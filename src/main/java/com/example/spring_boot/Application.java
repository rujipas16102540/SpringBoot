package com.example.spring_boot;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.spring_boot.repository.UserRepository;


@SpringBootApplication
public class Application {

	@Autowired
	UserRepository UserRepo;

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

	@RestController
	public class HelloController {
		@GetMapping("/")
		public String index() {
			return "Spring Boot is running!";
		}
	}

}
