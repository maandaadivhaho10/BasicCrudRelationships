package com.rl.rlationship.repositoriy;

import com.rl.rlationship.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
}
