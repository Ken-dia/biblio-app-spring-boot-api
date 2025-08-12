package com.kendia.biblio_app.mappers;

import com.kendia.biblio_app.Models.User;
import com.kendia.biblio_app.dtos.UserDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDto toUserDto(User user);
    User toUser(UserDto userDto);
}
