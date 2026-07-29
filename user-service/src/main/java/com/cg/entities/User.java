package com.cg.entities;


import jakarta.persistence.*;

@Entity
@Table
public class User {
	
	private int id;
	private String name;
	private String email;
	private String city;
	
}
