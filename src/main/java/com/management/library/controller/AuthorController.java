package com.management.library.controller;

import com.management.library.dto.AuthorRequestData;
import com.management.library.dto.AuthorResponse;
import com.management.library.dto.AuthorResponseData;
import com.management.library.service.AuthorService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/authors")
public class AuthorController {

    @Autowired
    private AuthorService authorService;

    @PostMapping()
    public AuthorResponseData createAuthor(@RequestBody AuthorRequestData requestData) throws Exception{
        return authorService.createAuthorEntry(requestData);
    }

    @GetMapping()
    public List<AuthorResponse> getAllAuthors(){
        return authorService.getAllAuthors();
    }

    @GetMapping("/{id}")
    public ResponseEntity<AuthorResponse> getAuthorById(@PathVariable Long id) throws Exception{
        AuthorResponse response = authorService.getAuthor(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AuthorResponse> updateAuthorById(
            @PathVariable Long id, @RequestBody AuthorRequestData request) throws Exception {

        AuthorResponse response = authorService.updateAuthorById(id, request);
        return ResponseEntity.ok(response);
    }
}
