package com.tayeb.users;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.tayeb.users.entities.Role;
import com.tayeb.users.entities.User;
import com.tayeb.users.service.UserService;

import jakarta.annotation.PostConstruct;

@SpringBootApplication
public class UsersMicroserviceApplication {

	public static void main(String[] args) {
		SpringApplication.run(UsersMicroserviceApplication.class, args);
	}
	@Autowired
	UserService userService;
	/*@PostConstruct
	void init_users() {
		 //ajouter les rôles
		 userService.addRole(new Role(null,"ADMIN"));
		 userService.addRole(new Role(null,"USER"));
		 //ajouter les users
		 userService.saveUser(new User(null,"Admin","123",true,null));
		 userService.saveUser(new User(null,"Tayeb","123",true,null));
		 userService.saveUser(new User(null,"Hamadi","123",true,null));
		 //ajouter les rôles aux users
		 userService.addRoleToUser("Admin", "ADMIN");
		 userService.addRoleToUser("Admin", "USER");
		 userService.addRoleToUser("Tayeb", "USER");
		 userService.addRoleToUser("hamadi", "USER");
	}*/
	
}
