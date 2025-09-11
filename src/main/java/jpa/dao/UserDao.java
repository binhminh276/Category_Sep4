package jpa.dao;

import jpa.entity.Users;

public interface UserDao {
    Users findById(Long id);
    void update(Users user);
    
}
