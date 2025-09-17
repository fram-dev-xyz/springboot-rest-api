package com.example.springboot.rest.repository;

import com.example.springboot.rest.model.entity.Suburb;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SuburbRepository extends JpaRepository<Suburb, Integer> {

}
