package com.grigoriev.onlinelibrary.repositories;

import com.grigoriev.onlinelibrary.models.Book;
import com.grigoriev.onlinelibrary.models.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BooksRepository extends JpaRepository<Book, Integer> {

    List<Book> findByTitleStartingWith(String title);
}
