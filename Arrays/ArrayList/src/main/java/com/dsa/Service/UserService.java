package com.dsa.Service;

import java.util.List;

import com.dsa.Model.User;

public interface UserService {
    void registerUser(User user);
    List<User> getAllUsers();
    List<User> getAllUsersByName(String name);
    User getUserByEmail(String email);
    void updateUserEmail(String email, String newEmail);
    void updateUserPassword(String email, String newPassword);
    void deleteUser(String email);

}
