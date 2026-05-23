package ru.galyameev.usercrud.controller.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import ru.galyameev.usercrud.controller.UserController;
import ru.galyameev.usercrud.model.dto.CreateUserRq;
import ru.galyameev.usercrud.model.dto.UpdateUserRq;
import ru.galyameev.usercrud.model.dto.UserRs;
import ru.galyameev.usercrud.service.UserService;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class UserControllerImpl implements UserController {

    private final UserService userService;

    @Override
    public List<UserRs> getAllUsers() {
        return userService.getAllUsers();
    }

    @Override
    public UserRs getUser(UUID userId) {
        return userService.getUser(userId);
    }

    @Override
    public UserRs createUser(CreateUserRq createUserRq) {
        return userService.createUser(createUserRq);
    }

    @Override
    public void deleteUser(UUID userId) {
        userService.deleteUser(userId);
    }

    @Override
    public UserRs updateUser(UUID userId, UpdateUserRq updateUserRq) {
        return userService.updateUser(userId, updateUserRq);
    }
}
