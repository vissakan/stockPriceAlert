package com.justin.project.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.justin.project.model.User;

@Repository
public interface UserRepository extends JpaRepository<User,Long>
{
	Optional<User> findByEmail(String email); //Method declaration that tells Spring Data JPA to find a User
											  //entity by the email field.
}
