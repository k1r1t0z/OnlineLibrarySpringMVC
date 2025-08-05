package com.grigoriev.onlinelibrary.services;

import com.grigoriev.onlinelibrary.models.Book;
import com.grigoriev.onlinelibrary.models.Person;
import com.grigoriev.onlinelibrary.repositories.BooksRepository;
import com.grigoriev.onlinelibrary.repositories.PeopleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class BooksService {

    private final BooksRepository booksRepository;
    private final PeopleRepository peopleRepository;

    @Autowired
    public BooksService(BooksRepository booksRepository, PeopleRepository peopleRepository) {
        this.booksRepository = booksRepository;
        this.peopleRepository = peopleRepository;
    }

    public List<Book> findAll() {
        return booksRepository.findAll();
    }

    public List<Book> sortBooks() {
        return booksRepository.findAll(Sort.by("year"));
    }

    public Book findOne(int id) {
        Optional<Book> book = booksRepository.findById(id);
        return book.orElse(null);
    }

    public Person getPersonByPersonId(int bookId) {
        Book book = booksRepository.findById(bookId).orElse(null);
        if(book == null) return null;
        return book.getOwner();
    }

    @Transactional
    public void create(Book book) {
        booksRepository.save(book);
    }

    @Transactional
    public void update(int id, Book updateBook) {
        updateBook.setId(id);
        booksRepository.save(updateBook);
    }

    @Transactional
    public void freeBook(int id) {
        Book book = booksRepository.findById(id).orElse(null);
        if (book != null) {
            book.setOwner(null);
            booksRepository.save(book);
        }
    }

    @Transactional
    public void setPersonByBook(int bookId, int personId) {
        Book book = booksRepository.findById(bookId).orElseThrow();
        Person person = peopleRepository.findById(personId).orElseThrow();
        book.setOwner(person);
    }

    @Transactional
    public void delete(int id) {
        booksRepository.deleteById(id);
    }

    public List<Book> findBooks(String title) {
        return booksRepository.findByTitleStartingWith(title);
    }
}
