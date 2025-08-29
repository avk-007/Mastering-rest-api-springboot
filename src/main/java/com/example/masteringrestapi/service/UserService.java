package com.example.masteringrestapi.service;

import com.example.masteringrestapi.dto.RegisterDTO;
import com.example.masteringrestapi.entity.User;

public interface UserService {
    User register(RegisterDTO dto);
    User findByUsername(String username);
    void delete(Long id);
}
