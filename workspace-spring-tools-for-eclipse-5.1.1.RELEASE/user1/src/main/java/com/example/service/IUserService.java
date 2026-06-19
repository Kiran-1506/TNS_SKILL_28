package com.example.service;

import com.example.model.User;
import java.util.List;

public interface IUserService {

    User addUser(User user);

    List<User> getAllUsers();
}