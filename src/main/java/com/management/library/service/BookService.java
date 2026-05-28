package com.management.library.service;

import com.management.library.dto.BookRequest;
import com.management.library.dto.BookResponse;
import com.management.library.entity.Author;
import com.management.library.entity.Book;
import com.management.library.repository.AuthorRepository;
import com.management.library.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {
    public final AuthorRepository authorRepository;
    public final BookRepository bookRepository;

    public BookService(AuthorRepository authorRepository, BookRepository bookRepository) {
        this.authorRepository = authorRepository;
        this.bookRepository = bookRepository;
    }

    public BookResponse createBook(BookRequest request) throws Exception {

        String title = request.getTitle();
        String isbn = request.getIsbn();
        Long authorId = request.getAuthorId();

        if(title == null || title.isBlank()){
            throw new Exception("Title cannot be null");
        }
        if(isbn == null || isbn.isBlank()){
            throw new Exception("ISBN cannot be null");
        }

        Author author = authorRepository.findById(authorId).orElseThrow(() -> new Exception("Author not found"));

        Book book = new Book();
        book.setTitle(title);
        book.setIsbn(isbn);
        book.setAvailable(true);
        book.setAuthor(author);

        Book savedBook = bookRepository.save(book);

        BookResponse response = new BookResponse();

        response.setId(savedBook.getId());
        response.setTitle(savedBook.getTitle());
        response.setIsbn(savedBook.getIsbn());
        response.setAvailable(savedBook.getAvailable());

        return response;
    }

    public List<BookResponse> getBooks(Boolean availability) {

        List<Book> books = bookRepository.findByAvailable(availability);
        List<BookResponse> responseList = new ArrayList<>();

        for(Book book : books){
            BookResponse response = new BookResponse();
            response.setId(book.getId());
            response.setTitle(book.getTitle());
            response.setIsbn(book.getIsbn());
            response.setAvailable(book.getAvailable());
            responseList.add(response);
        }
        return responseList;
    }

    public BookResponse getBookById(Long id) throws Exception {

        Book book = bookRepository.findById(id).orElseThrow(() -> new Exception("Book not found"));

        BookResponse response = new BookResponse();
        response.setId(book.getId());
        response.setTitle(book.getTitle());
        response.setIsbn(book.getIsbn());
        response.setAvailable(
                book.getAvailable());
        return response;
    }

    public BookResponse updateBook(Long id, BookRequest request) throws Exception {

        Book book = bookRepository.findById(id)
                        .orElseThrow(() -> new Exception("Book not found"));

        Author author = authorRepository.findById(request.getAuthorId()).orElseThrow(() ->
                        new Exception("Author not found"));

        book.setTitle(request.getTitle());
        book.setIsbn(request.getIsbn());
        book.setAuthor(author);

        Book updatedBook = bookRepository.save(book);

        BookResponse response = new BookResponse();
        response.setId(updatedBook.getId());
        response.setTitle(updatedBook.getTitle());
        response.setIsbn(updatedBook.getIsbn());
        response.setAvailable(updatedBook.getAvailable());

        return response;
    }

    public void deleteBook(Long id) throws Exception {

        Book book = bookRepository.findById(id).orElseThrow(() ->
                                new Exception("Book not found"));
        bookRepository.delete(book);
    }
}
