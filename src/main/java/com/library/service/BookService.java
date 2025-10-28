package com.library.service;


import com.library.model.Book;
import com.library.repository.Bookrepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
   Bookrepository bookrepository = new Bookrepository();

    public BookService(Bookrepository bookrepository) {
        this.bookrepository = bookrepository;
    }

    public void saveBook (Book book)
    {
        if (!bookrepository.SearchTitle(book.getTitle()))
            bookrepository.add(book);

    }

    public int Inventory (String category)
    {
        return bookrepository.SearchCategory(category).size();
    }

public void updatePrice()
{
    for (Book i: bookrepository.getAll())
    {
       double oldPrince= i.getPrice();
       double newPrince = 0.01*oldPrince + oldPrince;
       i.setPrice(newPrince);
    }
}
    public void deleteBook(String isbn)
    {
        bookrepository.Delete(isbn);
    }

    public List<Book> getAllBooks(){
        return bookrepository.getAll();
    }

}
