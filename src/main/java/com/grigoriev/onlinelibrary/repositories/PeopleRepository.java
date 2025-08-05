package com.grigoriev.onlinelibrary.repositories;

import com.grigoriev.onlinelibrary.models.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PeopleRepository extends JpaRepository<Person, Integer> {
    Integer id(int id);
}
