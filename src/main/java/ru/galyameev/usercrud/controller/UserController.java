package ru.galyameev.usercrud.controller;

import org.springframework.web.bind.annotation.*;
import ru.galyameev.usercrud.model.dto.CreateUserRq;
import ru.galyameev.usercrud.model.dto.UpdateUserRq;
import ru.galyameev.usercrud.model.dto.UserRs;

import java.util.List;
import java.util.UUID;

@RequestMapping("/users")
public interface UserController {

    @GetMapping
    List<UserRs> getAllUsers();

    @GetMapping("/{userId}")
    UserRs getUser(@PathVariable("userId") UUID userId);

    @PostMapping
    UserRs createUser(@RequestBody CreateUserRq createUserRq);

    @DeleteMapping("/{userId}")
    void deleteUser(@PathVariable("userId") UUID userId);

    @PatchMapping("/{userId}")
    UserRs updateUser(@PathVariable("userId") UUID userId, @RequestBody UpdateUserRq updateUserRq);
}
