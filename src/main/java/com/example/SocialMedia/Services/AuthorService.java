package com.example.SocialMedia.Services;

import com.example.SocialMedia.Dto.AuthorRes;
import com.example.SocialMedia.Dto.CreateAuthorReq;
import com.example.SocialMedia.Exception.AuthorNotFoundException;
import com.example.SocialMedia.Exception.DuplicateEmailException;
import com.example.SocialMedia.Exception.DuplicateUsernameException;
import com.example.SocialMedia.Model.Author;
import com.example.SocialMedia.Repository.AuthorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthorService {

    private final AuthorRepository authorRepository;


    public AuthorRes createAuthor(CreateAuthorReq request) {

        if (authorRepository.existsByUsername(request.getUsername())) {
            throw new DuplicateUsernameException(
                    "Username already exists"
            );
        }

        if (authorRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateEmailException(
                    "Email already exists"
            );
        }

        Author author = Author.builder()
                .fullName(request.getFullName())
                .username(request.getUsername())
                .email(request.getEmail())
                .build();

        Author savedAuthor = authorRepository.save(author);

        return mapToAuthorResponse(
                savedAuthor,
                "Author created successfully"
        );
    }


    public AuthorRes getAuthorById(Long id) {

        Author author = authorRepository.findById(id)
                .orElseThrow(() ->
                        new AuthorNotFoundException(
                                "Author not found with ID: " + id
                        )
                );

        return mapToAuthorResponse(
                author,
                "Author retrieved successfully"
        );
    }


    public AuthorRes getAuthorByUsername(String username) {

        Author author = authorRepository.findByUsername(username)
                .orElseThrow(() ->
                        new AuthorNotFoundException(
                                "Author not found with username: " + username
                        )
                );

        return mapToAuthorResponse(
                author,
                "Author retrieved successfully"
        );
    }


    public AuthorRes getAuthorByEmail(String email) {

        Author author = authorRepository.findByEmail(email)
                .orElseThrow(() ->
                        new AuthorNotFoundException(
                                "Author not found with email: " + email
                        )
                );

        return mapToAuthorResponse(
                author,
                "Author retrieved successfully"
        );
    }


    public List<AuthorRes> getAllAuthors() {

        return authorRepository.findAll()
                .stream()
                .map(author -> mapToAuthorResponse(author, "Author retrieved successfully"))
                .toList();
    }


    public List<AuthorRes> getAuthorsByPeriod(
            LocalDateTime startDate,
            LocalDateTime endDate
    ) {

        return authorRepository.findByCreatedAtBetween(startDate, endDate)
                .stream()
                .map(author -> mapToAuthorResponse(author, "Author retrieved successfully"))
                .toList();
    }


    public AuthorRes updateBio(
            Long id,
            String bio
    ) {

        Author author = authorRepository.findById(id)
                .orElseThrow(() ->
                        new AuthorNotFoundException(
                                "Author not found with ID: " + id
                        )
                );

        author.setBio(bio);

        Author updatedAuthor = authorRepository.save(author);

        return mapToAuthorResponse(
                updatedAuthor,
                "Bio updated successfully"
        );
    }


    public AuthorRes updateProfile(
            Long id,
            CreateAuthorReq request
    ) {

        Author author = authorRepository.findById(id)
                .orElseThrow(() ->
                        new AuthorNotFoundException(
                                "Author not found with ID: " + id
                        )
                );

        if (!author.getUsername().equals(request.getUsername())
                && authorRepository.existsByUsername(request.getUsername())) {

            throw new DuplicateUsernameException(
                    "Username already exists"
            );
        }


        if (!author.getEmail().equals(request.getEmail())
                && authorRepository.existsByEmail(request.getEmail())) {

            throw new DuplicateEmailException(
                    "Email already exists"
            );
        }


        author.setFullName(request.getFullName());
        author.setUsername(request.getUsername());
        author.setEmail(request.getEmail());

        Author updatedAuthor = authorRepository.save(author);

        return mapToAuthorResponse(
                updatedAuthor,
                "Profile updated successfully"
        );
    }


    public String deleteAuthor(Long id) {

        Author author = authorRepository.findById(id)
                .orElseThrow(() ->
                        new AuthorNotFoundException(
                                "Author not found with ID: " + id
                        )
                );

        authorRepository.delete(author);

        return "Author deleted successfully";
    }

    private AuthorRes mapToAuthorResponse(
            Author author,
            String message
    ) {

        return AuthorRes.builder()
                .message(message)
                .fullName(author.getFullName())
                .username(author.getUsername())
                .email(author.getEmail())
                .createdAt(author.getCreatedAt())
                .build();
    }
}