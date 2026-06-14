package com.mcsp.userservice.Repos;

import com.mcsp.userservice.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User, Long> {
}
