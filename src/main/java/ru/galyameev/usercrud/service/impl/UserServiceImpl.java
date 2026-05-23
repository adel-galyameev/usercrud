package ru.galyameev.usercrud.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.galyameev.usercrud.convertor.UserConvertor;
import ru.galyameev.usercrud.model.dto.CreateUserRq;
import ru.galyameev.usercrud.model.dto.UpdateUserRq;
import ru.galyameev.usercrud.model.dto.UserRs;
import ru.galyameev.usercrud.repository.UserRepository;
import ru.galyameev.usercrud.service.UserService;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserConvertor userConvertor;

    @Override
    public List<UserRs> getAllUsers() {
        return userConvertor.convert(userRepository.findAll());
    }

    @Override
    public UserRs getUser(UUID userId) {
        return userConvertor.convert(userRepository.getById(userId));
    }

    @Override
    public UserRs createUser(CreateUserRq createUserRq) {
        return userConvertor.convert(userRepository.save(userConvertor.convert(createUserRq)));
    }

    @Override
    public void deleteUser(UUID userId) {
        userRepository.deleteById(userId);
    }

    @Override
    public UserRs updateUser(UUID userId, UpdateUserRq updateUserRq) {
        return userConvertor.convert(userRepository.save(userConvertor.convert(userId, updateUserRq)));
    }
}
