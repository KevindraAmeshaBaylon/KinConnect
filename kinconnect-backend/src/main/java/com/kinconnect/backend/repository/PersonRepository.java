package com.kinconnect.backend.repository;

import com.kinconnect.backend.entity.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PersonRepository extends JpaRepository<Person, Long> {
        List<Person> findByFullNameContainingIgnoreCase(String query);
}
