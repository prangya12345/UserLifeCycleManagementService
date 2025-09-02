package com.example.demo.user.entity;

import java.time.LocalDate;
import java.util.List;

import org.springframework.boot.autoconfigure.amqp.RabbitConnectionDetails.Address;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="users")
public class User {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	
	@Column(name="first_name")
		
	private String firstName;
	
	
	@Column(name="last_name") 
	
	private String lastName;
	
	@Column(name="email_address",unique = true, nullable = false)
	private String emailAddress;
    
	@Column(name="create_date")
	private LocalDate createDate;
	
	
	@PrePersist
	protected void onCreate() {
		this.createDate=LocalDate.now();
	}
	
	

	
	
	
	
  
}


