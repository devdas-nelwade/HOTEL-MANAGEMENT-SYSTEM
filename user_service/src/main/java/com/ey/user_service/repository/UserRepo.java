package com.ey.user_service.repository;

import com.ey.user_service.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

public interface UserRepo extends JpaRepository<User,Integer> {
   User findByName(String name);
}
