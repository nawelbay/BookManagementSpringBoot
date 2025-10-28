package com.library.repository;

import com.library.model.Book;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class Bookrepository {

public List<Book> Library = new ArrayList<Book>();

public void add(Book book) {
    Library.add(book);
}

public Book get(int id) {
    for (Book book : Library) {
        if (book.getId() == id) {
            return book;
        }
    } return null;
}

public List<Book> getAll() {
    return Library;
}
public boolean SearchTitle(String title) {
    for (Book book : Library) {
        if (book.getTitle().equals(title)) {
            return true;
        }
    } return false;
}

    public List <Book> SearchCategory(String category) {
      List<Book> books = new ArrayList<>();
        for (Book book : Library) {
            if (book.getCategory().equals(category)) {
                books.add(book);
            }
        } return books;
    }

public void UpdatePrice (double price){
    for (Book book : Library) {
            book.setPrice(price);
    }
}
public void Delete(String isbn) {
    Library.removeIf(book -> book.getIsbn().equals(isbn));
}

}
