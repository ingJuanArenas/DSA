package com.dsa.Service.Impl;

import java.util.List;

import com.dsa.Exceptions.AlreadyExistsException;
import com.dsa.Exceptions.NotFoundException;
import com.dsa.Model.User;
import com.dsa.Repository.UserRepository;
import com.dsa.Service.UserService;

public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
  
    
    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    @Override
    public void registerUser(User user) {
        var users = userRepository.getUsers();
        for (var u : users) {
            if (u.getEmail().equals(user.getEmail())) throw new AlreadyExistsException("User with that email already exists");
        }

         users.add(user);
        userRepository.setUsers(users);
      

        
    }

    @Override
    public List<User> getAllUsers() {
        var users = userRepository.getUsers();
         if (users.isEmpty()) throw new NotFoundException("No exists users yet");
        return users;
    }

    @Override
    public List<User> getAllUsersByName(String name) {
       var users = userRepository.getUsers().stream().filter(u-> u.getName().equals(name)).toList();
       if (users.isEmpty()) throw new NotFoundException("No exists users with that name");
       return users;
    }

    @Override
    public User getUserByEmail(String email) {
       var user= userRepository.getUsers().stream().filter(u-> u.getEmail().equals(email))
       .findFirst()
        .orElseThrow(()->  new NotFoundException("No exists users with thath email"));
         return user;
                                                }

    @Override
    public void updateUserEmail(String email, String newEmail) {
       var user = getUserByEmail(email);
       user.setEmail(newEmail);
    }

    @Override
    public void updateUserPassword(String email, String newPassword) {
        var user= getUserByEmail(email);
        user.setPassword(newPassword);
    }

    @Override
    public void deleteUser(String email) {
        var user = getUserByEmail(email);
        var users = userRepository.getUsers();
        users.remove(user);
        userRepository.setUsers(users);
    }
    

}
