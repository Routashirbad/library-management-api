package com.management.library.service;

import com.management.library.dto.BookResponse;
import com.management.library.entity.Author;
import com.management.library.entity.Book;
import com.management.library.repository.AuthorRepository;
import com.management.library.repository.BookRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private BookService bookService;

    @Test
    void getBookByIdTest()
            throws Exception {

        Author author = new Author();

        Book book = new Book();
        book.setId(1L);
        book.setTitle("Java");
        book.setAuthor(author);

        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));
        BookResponse response = bookService.getBookById(1L);

        assertEquals("Java", response.getTitle());
    }
}
