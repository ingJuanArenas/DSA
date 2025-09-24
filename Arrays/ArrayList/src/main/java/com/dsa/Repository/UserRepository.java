package com.dsa.Repository;

import java.util.ArrayList;
import java.util.List;

import com.dsa.Model.User;

public class UserRepository {
    private List<User> users = new ArrayList<>();

    public List<User> getUsers() {
        return users;
    }

    public void setUsers(List<User> users) {
        this.users = users;
    }

    
}
