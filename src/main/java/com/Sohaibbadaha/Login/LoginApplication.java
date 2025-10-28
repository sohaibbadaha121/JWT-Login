package com.Sohaibbadaha.Login;

import com.Sohaibbadaha.Login.User.Role;
import com.Sohaibbadaha.Login.User.RoleRepo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableJpaAuditing
@EnableAsync
public class LoginApplication {

	public static void main(String[] args) {
		SpringApplication.run(LoginApplication.class, args);
	}

	@Bean
	public CommandLineRunner runner (RoleRepo roleRepo){
		return args -> {
			if (roleRepo.findByName("USER").isEmpty()) {
				Role role = new Role();
				role.setName("USER");
				roleRepo.save(role);
			}
		};
	}
}
