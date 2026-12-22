package com.nightshade.casino.banking.repository.user;

import com.nightshade.casino.banking.model.user.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
