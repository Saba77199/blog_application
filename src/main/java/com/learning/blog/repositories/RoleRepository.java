package com.learning.blog.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.learning.blog.entities.Role;

public interface RoleRepository extends JpaRepository<Role, Integer>{

}
