package com.nightshade.casino.banking.service.user;

import com.nightshade.casino.banking.model.user.User;
import com.nightshade.casino.banking.repository.user.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService implements IUserService {
    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    @Override
    public User createUser(String firstName, String lastName) {
        return repository.save(new User(firstName, lastName));
    }
}
