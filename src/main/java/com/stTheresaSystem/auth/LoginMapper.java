package com.stTheresaSystem.auth;


import com.stTheresaSystem.auth.users.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface LoginMapper {
    CurrentUserResponseDto toDto (User user);
}
