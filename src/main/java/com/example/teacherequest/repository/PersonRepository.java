package com.example.teacherequest.repository;

import com.example.teacherequest.model.Anothers;
import com.example.teacherequest.model.Person;

import org.springframework.data.jpa.repository.JpaRepository;

import java.io.Serializable;

public interface PersonRepository extends JpaRepository<Person, Long> {
}