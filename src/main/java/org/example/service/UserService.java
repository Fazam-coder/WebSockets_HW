package org.example.service;

import org.example.dto.UserDto;
import org.example.entity.User;

public interface UserService {
    UserDto findByUsername(String username);
    User findEntityByUsername(String username);
}
