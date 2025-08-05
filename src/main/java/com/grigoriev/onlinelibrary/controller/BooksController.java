package com.grigoriev.onlinelibrary.controller;

import com.grigoriev.onlinelibrary.models.Book;
import com.grigoriev.onlinelibrary.models.Person;
import com.grigoriev.onlinelibrary.services.BooksService;
import com.grigoriev.onlinelibrary.services.PeopleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@Controller
@RequestMapping("/books")
public class BooksController {

    private final BooksService booksService;
    private final PeopleService peopleService;

    @Autowired
    public BooksController(BooksService booksService, PeopleService peopleService) {
        this.booksService = booksService;
        this.peopleService = peopleService;
    }

    @GetMapping()
    public String showAll(Model model) {
        model.addAttribute("book", booksService.findAll());
        return "books/show_all";
    }

    @GetMapping("/sort_by_year")
    public String sortBooks(Model model) {
        model.addAttribute("sortBooks", booksService.sortBooks());
        return "books/show_sort_books";
    }

    @GetMapping("/{id}")
    public String showOne(@PathVariable("id") int id, Model model) {
        Book book = booksService.findOne(id);
        model.addAttribute("book", book);
        model.addAttribute("person", booksService.getPersonByPersonId(id));

        if(book.getOwner() == null) {
            model.addAttribute("people", peopleService.findAll());
        }
        return "books/show_one";
    }

    @GetMapping("/new")
    public String newBook(Model model) {
        model.addAttribute("book", new Book());
        return "books/new";
    }

    @PostMapping()
    public String create(@ModelAttribute("createBook") Book book) {
        booksService.create(book);
        return "redirect:/books";
    }

    @GetMapping("/{id}/edit")
    public String edit(@PathVariable("id") int id, Model model) {
        model.addAttribute("book", booksService.findOne(id));
        return "books/edit";
    }

    @PatchMapping("/{id}")
    public String update(@ModelAttribute("book") Book book, @PathVariable("id") int id) {
        booksService.update(id, book);
        return "redirect:/books";
    }

    @PatchMapping("/{id}/free")
    public String freeBook(@PathVariable("id") int id) {
        booksService.freeBook(id);
        return "redirect:/books/" + id;
    }

    @PatchMapping("/{id}/set_person")
    public String setPersonByBook(@PathVariable("id") int id, @RequestParam("personId") int personId) {
        booksService.setPersonByBook(id, personId);
        return "redirect:/books/" + id;
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable("id") int id) {
        booksService.delete(id);
        return "redirect:/books";
    }

    @GetMapping("/search")
    public String search(@RequestParam(value = "title", required = false) String title, Model model) {
        if (title != null && !title.isBlank()) {
            List<Book> foundBooks = booksService.findBooks(title);
            model.addAttribute("books", foundBooks);
        } else {
            model.addAttribute("books", Collections.emptyList());
        }
        return "books/search";
    }
}
