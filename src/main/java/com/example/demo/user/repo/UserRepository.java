package com.example.demo.user.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.user.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
	
//	@Modifying
//	@Query("UPDATE User e SET e.firstName = :firstName WHERE e.id = :id")
//	int updateFirstName(@Param("id") int id,@Param("firstName") String firstName);
//	
//	

}
