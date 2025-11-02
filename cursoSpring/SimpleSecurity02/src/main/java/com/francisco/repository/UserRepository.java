package com.francisco.repository;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;

import com.francisco.entity.User;

public interface UserRepository extends CrudRepository<User, Long> {
	public Optional<User> findByUsername(String username);
}
