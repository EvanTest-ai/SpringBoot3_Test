package com.example.SpringBoot_Test.repository;

import com.example.SpringBoot_Test.model.Sample;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SampleRepository extends JpaRepository<Sample, Long> {

    // Spring Data JPA 自動依方法名稱產生 SQL
    List<Sample> findByNameContaining(String name);
}
