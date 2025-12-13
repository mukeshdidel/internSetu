package com.mukesh.internSetuBe.repository;

import com.mukesh.internSetuBe.models.College;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface CollegeRepo extends JpaRepository<College, Long> {

    boolean existsByEmailDomain(String emailDomain);

    <T> Optional<T> findById(Long id, Class<T> type);

    <T> List<T> findBy(Class<T> type);
}
