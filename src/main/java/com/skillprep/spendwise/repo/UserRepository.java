package com.skillprep.spendwise.repo;

import com.skillprep.spendwise.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByEmail(String email);
    User findById(long id);
}
