package com.example.SocialMedia.Controller;

import com.example.SocialMedia.Dto.CreatePostReq;
import com.example.SocialMedia.Dto.PostRes;
import com.example.SocialMedia.Services.PostService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;


    @PostMapping
    public ResponseEntity<PostRes> createPost(@Valid @RequestBody CreatePostReq request) {
        return new ResponseEntity<>(postService.createPost(request), HttpStatus.CREATED);
    }


    @GetMapping
    public ResponseEntity<List<PostRes>> getAllPosts() {
        return ResponseEntity.ok(postService.getAllPosts());
    }


    @GetMapping("/author/{authorId}")
    public ResponseEntity<List<PostRes>> getPostsByAuthor(@PathVariable Long authorId) {
        return ResponseEntity.ok(postService.getPostsByAuthor(authorId));
    }


    @GetMapping("/{id}")
    public ResponseEntity<PostRes> getPostById(@PathVariable Long id) {
        return ResponseEntity.ok(postService.getPostById(id));
    }


    @PutMapping("/{id}")
    public ResponseEntity<PostRes> updatePost(
            @PathVariable Long id,
            @Valid @RequestBody CreatePostReq request) {

        return ResponseEntity.ok(postService.updatePost(id, request));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePost(@PathVariable Long id) {
        return ResponseEntity.ok(postService.deletePost(id));
    }


    @DeleteMapping("/author/{authorId}")
    public ResponseEntity<String> deletePostsByAuthor(@PathVariable Long authorId) {
        return ResponseEntity.ok(postService.deletePostsByAuthor(authorId));
    }


    @DeleteMapping("/period")
    public ResponseEntity<String> deletePostsByPeriod(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {

        return ResponseEntity.ok(postService.deletePostsByPeriod(startDate, endDate));
    }
}
