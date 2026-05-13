package com.resumebuilder.demoresumebuilder.Repository;

import com.resumebuilder.demoresumebuilder.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.Optional;

public interface UserRepository extends JpaRepository<User ,Long> {
    User findByUsername(String username);

    Optional<User> findByusername(String username);
}
