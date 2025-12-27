package com.examly.springapp.service;

import com.examly.springapp.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface UserService {
    List<User> getAllUsers();
    User getUserById(Long id);
    User saveUser(User user);
    void deleteUser(Long id);
    List<User> getUsersByRole(String role);
    Page<User> getUsersWithPagination(Pageable pageable);
    User updateUserRole(Long id, String role);
}