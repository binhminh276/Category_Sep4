package jpa.services.Impl;

import jpa.dao.UserDao;
import jpa.dao.Impl.UserDaoImpl;
import jpa.entity.Users;
import jpa.services.UserService;

public class UserServiceImpl implements UserService{

	private final UserDao userDao = new UserDaoImpl();
	@Override
	public Users getUser(Long id) {
		return userDao.findById(id);
	}

	@Override
	public void updateUser(Users user) {
		// TODO Auto-generated method stub
		userDao.update(user);
	}

}
