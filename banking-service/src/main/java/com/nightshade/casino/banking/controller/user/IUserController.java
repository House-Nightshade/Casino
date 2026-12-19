package com.nightshade.casino.banking.controller.user;

import com.nightshade.casino.banking.controller.user.requests.CreateUserRequest;
import com.nightshade.casino.banking.controller.user.views.UserView;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;

public interface IUserController {
    @PostMapping("/casino/bank/api/user")
    @ResponseStatus(HttpStatus.CREATED)
    UserView createUser(@Valid @RequestBody CreateUserRequest request);
}
