package com.example.demo.user.repo;

import org.springframework.stereotype.Repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

@Repository
public class UserCustomRepository {
	
	@PersistenceContext
	private EntityManager entityManager;
	
	@Transactional
	public void updateLastName(int id,String lastName) {
		entityManager.getTransaction().begin();
		entityManager.createQuery("UPDATE User e SET e.lastName=: lastName WHERE e.id=: id").
		setParameter("lastName", lastName)
		.setParameter("id", id).executeUpdate();
		entityManager.getTransaction().commit();
		
		
	}

}
