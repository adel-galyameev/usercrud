package ru.galyameev.usercrud.service;

import ru.galyameev.usercrud.model.dto.CreateUserRq;
import ru.galyameev.usercrud.model.dto.UpdateUserRq;
import ru.galyameev.usercrud.model.dto.UserRs;

import java.util.List;
import java.util.UUID;

public interface UserService {

    List<UserRs> getAllUsers();

    UserRs getUser(UUID userId);

    UserRs createUser(CreateUserRq createUserRq);

    void deleteUser(UUID userId);

    UserRs updateUser(UUID userId, UpdateUserRq updateUserRq);
}
