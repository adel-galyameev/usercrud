package ru.galyameev.usercrud.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.galyameev.usercrud.model.entity.User;

import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
}
