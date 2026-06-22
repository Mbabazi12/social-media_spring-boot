package com.example.SocialMedia.Controller;

import com.example.SocialMedia.Dto.AuthorRes;
import com.example.SocialMedia.Dto.CreateAuthorReq;
import com.example.SocialMedia.Services.AuthorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/authors")
@RequiredArgsConstructor
public class AuthorController {

    private final AuthorService authorService;


    @PostMapping
    public ResponseEntity<AuthorRes> createAuthor(@Valid @RequestBody CreateAuthorReq request) {
        return new ResponseEntity<>(authorService.createAuthor(request), HttpStatus.CREATED);
    }


    @GetMapping("/{id}")
    public ResponseEntity<AuthorRes> getAuthorById(@PathVariable Long id) {
        return ResponseEntity.ok(authorService.getAuthorById(id));
    }


    @GetMapping("/username/{username}")
    public ResponseEntity<AuthorRes> getAuthorByUsername(@PathVariable String username) {
        return ResponseEntity.ok(authorService.getAuthorByUsername(username));
    }


    @GetMapping("/email/{email}")
    public ResponseEntity<AuthorRes> getAuthorByEmail(@PathVariable String email) {
        return ResponseEntity.ok(authorService.getAuthorByEmail(email));
    }


    @GetMapping
    public ResponseEntity<List<AuthorRes>> getAllAuthors() {
        return ResponseEntity.ok(authorService.getAllAuthors());
    }


    @GetMapping("/period")
    public ResponseEntity<List<AuthorRes>> getAuthorsByPeriod(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {

        return ResponseEntity.ok(authorService.getAuthorsByPeriod(startDate, endDate));
    }


    @PatchMapping("/{id}/bio")
    public ResponseEntity<AuthorRes> updateBio(
            @PathVariable Long id,
            @RequestParam String bio) {

        return ResponseEntity.ok(authorService.updateBio(id, bio));
    }


    @PutMapping("/{id}")
    public ResponseEntity<AuthorRes> updateProfile(
            @PathVariable Long id,
            @Valid @RequestBody CreateAuthorReq request) {

        return ResponseEntity.ok(authorService.updateProfile(id, request));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAuthor(@PathVariable Long id) {
        return ResponseEntity.ok(authorService.deleteAuthor(id));
    }
}
