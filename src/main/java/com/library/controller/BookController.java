package com.library.controller;

import com.library.model.Book;
import com.library.service.BookService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    BookService bookService;
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }
@PostMapping("/addBook")
    public void addBook(@RequestBody  Book book) {
        bookService.saveBook(book);
}
@GetMapping("/AllBooks")  //retreive books by category
    public int getAllBooks(@RequestParam String category) {
       return bookService.Inventory(category);
}
    @GetMapping("/All")  //retreive books by category
    public List <Book> getAll() {
        return bookService.getAllBooks();
    }
@PutMapping("/updatePrice")
    public void updatePrice() {
        bookService.updatePrice();
}
@DeleteMapping("/DeleteBook/{isbn}")
    public void deleteBook(@PathVariable String isbn) {
        bookService.deleteBook(isbn);
}
}
