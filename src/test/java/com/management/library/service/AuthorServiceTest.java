package com.management.library.service;

import com.management.library.dto.AuthorRequest;
import com.management.library.dto.AuthorRequestData;
import com.management.library.dto.AuthorResponse;
import com.management.library.dto.AuthorResponseData;
import com.management.library.entity.Author;
import com.management.library.repository.AuthorRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuthorServiceTest {

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private AuthorService authorService;

    @Test
    void createAuthorTest() throws Exception {

        Author author = new Author();

        author.setId(1L);
        author.setName("JK Rowling");
        author.setEmail("jk@test.com");

        when(authorRepository.save(any())).thenReturn(author);

        AuthorRequestData data = new AuthorRequestData();
        AuthorRequest request = new AuthorRequest();
        request.setName("JK Rowling");
        request.setEmail("jk@test.com");

        data.setData(request);

        AuthorResponseData response = authorService.createAuthorEntry(data);

        assertNotNull(response);
        verify(authorRepository).save(any());
    }
}
