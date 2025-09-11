package jpa.services;

import jpa.entity.Users;

public interface UserService {
	Users getUser(Long id);
    void updateUser(Users user);
}
