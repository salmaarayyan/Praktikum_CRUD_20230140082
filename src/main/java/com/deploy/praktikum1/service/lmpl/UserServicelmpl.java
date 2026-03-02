package com.deploy.praktikum1.service.lmpl;

import com.deploy.praktikum1.model.dto.UserAddRequest;
import com.deploy.praktikum1.model.dto.UserDto;
import com.deploy.praktikum1.repository.UserRepository;
import com.deploy.praktikum1.service.UserService;
import com.deploy.praktikum1.util.ValidationUtil;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

public class UserServicelmpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ValidationUtil validationUtil;

    @Override
    public UserDto AddUser(UserAddRequest request) {
        return null;
    }

    @Override
    public List<UserDto> GetAllUser() {
        return List.of();
    }

    @Override
    public UserDto getUserById(String id) {
        return null;
    }

    @Override
    public UserDto UpdateUser(String id, UserAddRequest request) {
        return null;
    }

    @Override
    public void DeleteUser(String id) {

    }
}
