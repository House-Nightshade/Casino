package com.nightshade.casino.banking.controller.user;

import com.nightshade.casino.banking.controller.user.requests.CreateUserRequest;
import com.nightshade.casino.banking.controller.user.views.UserView;
import com.nightshade.casino.banking.model.user.User;
import com.nightshade.casino.banking.service.user.IUserService;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController implements IUserController {
    private final IUserService service;

    public UserController(IUserService service) {
        this.service = service;
    }

    @Override
    public UserView createUser(CreateUserRequest request) {
        User saved = service.createUser(request.firstName(), request.lastName());
        return new UserView(saved.getUserId(), saved.getFirstName(), saved.getLastName());
    }
}
