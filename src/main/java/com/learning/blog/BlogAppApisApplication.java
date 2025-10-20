package com.learning.blog;

import java.util.List;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.learning.blog.config.AppConstants;
import com.learning.blog.entities.Role;
import com.learning.blog.repositories.RoleRepository;

@SpringBootApplication
@MapperScan("com.learning.blog.repository.mybatis")
public class BlogAppApisApplication implements CommandLineRunner {

	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	private RoleRepository roleRepository;

	public static void main(String[] args) {
		SpringApplication.run(BlogAppApisApplication.class, args);
	}

	public void run(String... args) throws Exception {
		System.out.println(this.passwordEncoder.encode("Shifa@123"));

		try {
			Role adminUserRole = new Role();
			adminUserRole.setId(AppConstants.ADMIN_USER_ID);
			adminUserRole.setName(AppConstants.ROLE_ADMIN);

			Role normalUserRole = new Role();
			normalUserRole.setId(AppConstants.NORMAL_USER_ID);
			normalUserRole.setName(AppConstants.ROLE_NORMAL);
			List<Role> roles = List.of(adminUserRole, normalUserRole);
			List<Role> result = roleRepository.saveAll(roles);
			result.forEach(role -> System.out.println(role));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
