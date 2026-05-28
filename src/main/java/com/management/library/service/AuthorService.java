package com.management.library.service;

import com.management.library.dto.AuthorRequest;
import com.management.library.dto.AuthorRequestData;
import com.management.library.dto.AuthorResponse;
import com.management.library.dto.AuthorResponseData;
import com.management.library.entity.Author;
import com.management.library.exception.BadRequestException;
import com.management.library.repository.AuthorRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class AuthorService {

    private final AuthorRepository authorRepository;

    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    @Transactional
    public AuthorResponseData createAuthorEntry(AuthorRequestData request) throws Exception{
        AuthorResponseData responseData = new AuthorResponseData();
        AuthorResponse response = new AuthorResponse();

        String name = request.getData().getName();
        String email = request.getData().getEmail();
        if(name == null || name.isBlank()) {
            throw new BadRequestException("Author name cannot be null or empty");
        }
        if(email == null || email.isBlank()) {
            throw new BadRequestException("Author email cannot be null or empty");
        }
        saveAuthor(name,email,response);

        response.setName(name);
        responseData.setStatus("SUCCESS CREATING AUTHOR");
        responseData.setData(response);
        return responseData;
    }

    public void saveAuthor(String name,String email,AuthorResponse response){
        Author author = new Author();
        author.setName(name);
        author.setEmail(email);
        authorRepository.save(author);
        response.setId(author.getId());
        response.setEmail(author.getEmail());
    }

    public List<AuthorResponse> getAllAuthors() {
        List<Author> authors = authorRepository.findAll();
        List<AuthorResponse> responseList = new ArrayList<>();

        for(Author author : authors){
            AuthorResponse response = new AuthorResponse();
            response.setId(author.getId());
            response.setName(author.getName());
            response.setEmail(author.getEmail());
            responseList.add(response);
        }

        return responseList;
    }

    public AuthorResponse getAuthor(Long authorId) throws Exception{
        AuthorResponse response = new AuthorResponse();
        Optional<Author> author = Optional.ofNullable(authorRepository.findById(authorId).orElseThrow(() ->
                new Exception(
                        "Author not found with id : " + authorId
                )));
        if (author.isPresent()){
            response.setId(author.get().getId());
            response.setName(author.get().getName());
            response.setEmail(author.get().getEmail());
        }
        return response;
    }

    public AuthorResponse updateAuthorById(Long id, AuthorRequestData request) throws Exception {

        Author author = authorRepository.findById(id).orElseThrow(() ->
                                new Exception("Author not found with id : " + id));

        String name = request.getData().getName();
        String email = request.getData().getEmail();

        if(name == null || name.isBlank()){
            throw new Exception("Name cannot be null or empty");
        }
        if(email == null || email.isBlank()){
            throw new Exception("Email cannot be null or empty");
        }

        author.setName(name);
        author.setEmail(email);
        Author updatedAuthor = authorRepository.save(author);

        AuthorResponse response = new AuthorResponse();
        response.setId(updatedAuthor.getId());
        response.setName(updatedAuthor.getName());
        response.setEmail(updatedAuthor.getEmail());

        return response;
    }

}
