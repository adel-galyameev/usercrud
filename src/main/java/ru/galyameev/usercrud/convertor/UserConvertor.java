package ru.galyameev.usercrud.convertor;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import ru.galyameev.usercrud.model.dto.CreateUserRq;
import ru.galyameev.usercrud.model.dto.UpdateUserRq;
import ru.galyameev.usercrud.model.dto.UserRs;
import ru.galyameev.usercrud.model.entity.User;

import java.util.List;
import java.util.UUID;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface UserConvertor {

    UserRs convert(User user);

    List<UserRs> convert(List<User> user);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "connectDate", ignore = true)
    @Mapping(target = "disconnectDate", ignore = true)
    @Mapping(target = "createdDate", ignore = true)
    @Mapping(target = "updatedDate", ignore = true)
    User convert(CreateUserRq createUserRq);

    @Mapping(target = "id", source = "id")
    @Mapping(target = "createdDate", ignore = true)
    @Mapping(target = "updatedDate", ignore = true)
    User convert(UUID id, UpdateUserRq updateUserRq);
}
