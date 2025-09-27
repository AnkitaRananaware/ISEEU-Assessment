package com.example.library.service;

import com.example.library.dto.UserRegisterDTO;
import com.example.library.entity.UserEntity;

public interface UserService {
    UserEntity register(UserRegisterDTO req);
    UserEntity getByUsername(String username);
}
