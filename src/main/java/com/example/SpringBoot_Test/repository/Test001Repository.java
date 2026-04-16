package com.example.SpringBoot_Test.repository;

import com.example.SpringBoot_Test.model.Test001Entity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Test001Repository extends JpaRepository<Test001Entity, Long> {
}
