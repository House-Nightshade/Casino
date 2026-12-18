package com.nightshade.casino.banking.service.user;

import com.nightshade.casino.banking.model.user.User;

public interface IUserService {
    User createUser(String firstName, String lastName);
}
