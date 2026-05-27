package bai1.service.impl;

import bai1.entity.Book;
import bai1.service.BookService;
import com.example.bookapi.exception.ResourceNotFoundException;
import com.example.bookapi.model.Book;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class BookServiceImpl implements BookService {
    private final List<Book> books = new ArrayList<>();
    private Long currentId = 1L;

    @Override
    public List<Book> getAllBooks() {
        return books;
    }

    @Override
    public Book getBookById(Long id) {
        return books.stream()
                .filter(book -> book.getId().equals(id))
                .findFirst()
                .orElseThrow(() ->
                        new ResourceNotFoundException("Không tìm thấy sách có id = " + id));
    }

    @Override
    public Book createBook(Book book) {
        book.setId(currentId++);
        books.add(book);
        return book;
    }

    @Override
    public Book updateBook(Long id, Book updatedBook) {
        Book existingBook = getBookById(id);
        existingBook.setTitle(updatedBook.getTitle());
        existingBook.setAuthor(updatedBook.getAuthor());
        existingBook.setPrice(updatedBook.getPrice());

        return existingBook;
    }

    @Override
    public void deleteBook(Long id) {
        Book existingBook = getBookById(id);
        books.remove(existingBook);
    }
}