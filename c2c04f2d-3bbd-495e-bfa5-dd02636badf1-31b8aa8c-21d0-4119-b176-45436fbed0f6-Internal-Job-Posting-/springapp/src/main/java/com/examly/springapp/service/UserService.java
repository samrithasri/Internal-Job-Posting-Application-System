package com.examly.springapp.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.examly.springapp.model.User;
import java.util.List;

public interface UserService {
    User addUser(User user);
    Page<User> getAllUsers(Pageable pageable);
    List<User> getAllUsersList();
    User getUserById(Long id);
    User updateUser(Long id, User user);
}