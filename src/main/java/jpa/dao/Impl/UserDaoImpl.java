package jpa.dao.Impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import jpa.Configs.JPAConfig;
import jpa.dao.UserDao;
import jpa.entity.Users;

public class UserDaoImpl implements UserDao{

	@Override
	public Users findById(Long id) {
		EntityManager em = JPAConfig.getEntityManager();
        try {
            return em.find(Users.class, id);
        } finally {
            em.close();
        }
	}

	@Override
	public void update(Users user) {
		EntityManager em = JPAConfig.getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(user);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
	}

}
