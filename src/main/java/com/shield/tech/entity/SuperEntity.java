package com.shield.tech.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class SuperEntity 
{
  @Id
  @GeneratedValue(strategy = GenerationType.AUTO)
  int id;
  String name;
  String power;
  String country;
  String colorScheme;
  String phoneNumber;  
}