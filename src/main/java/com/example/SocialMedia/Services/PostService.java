package com.example.SocialMedia.Services;

import com.example.SocialMedia.Dto.CreatePostReq;
import com.example.SocialMedia.Dto.PostRes;
import com.example.SocialMedia.Exception.AuthorNotFoundException;
import com.example.SocialMedia.Exception.PostNotFoundException;
import com.example.SocialMedia.Model.Author;
import com.example.SocialMedia.Model.Post;
import com.example.SocialMedia.Repository.AuthorRepository;
import com.example.SocialMedia.Repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;
    private final AuthorRepository authorRepository;


    public PostRes createPost(CreatePostReq request) {

        Author author = authorRepository.findById(request.getAuthorId())
                .orElseThrow(() ->
                        new AuthorNotFoundException(
                                "Author not found with ID: " + request.getAuthorId()
                        )
                );

        Post post = Post.builder()
                .title(request.getTitle())
                .content(request.getContent())
                .visibility(request.getVisibility())
                .createdBy(author)
                .build();

        Post savedPost = postRepository.save(post);

        return mapToPostResponse(savedPost, "Post created successfully");
    }


    public List<PostRes> getAllPosts() {

        return postRepository.findAll()
                .stream()
                .map(post -> mapToPostResponse(post, "Post retrieved successfully"))
                .toList();
    }


    public List<PostRes> getPostsByAuthor(Long authorId) {

        // Verify author exists before fetching posts
        if (!authorRepository.existsById(authorId)) {
            throw new AuthorNotFoundException("Author not found with ID: " + authorId);
        }

        return postRepository.findByCreatedById(authorId)
                .stream()
                .map(post -> mapToPostResponse(post, "Post retrieved successfully"))
                .toList();
    }


    public PostRes getPostById(Long id) {

        Post post = postRepository.findById(id)
                .orElseThrow(() ->
                        new PostNotFoundException("Post not found with ID: " + id)
                );

        return mapToPostResponse(post, "Post retrieved successfully");
    }


    public PostRes updatePost(Long id, CreatePostReq request) {

        Post post = postRepository.findById(id)
                .orElseThrow(() ->
                        new PostNotFoundException("Post not found with ID: " + id)
                );

        post.setTitle(request.getTitle());
        post.setContent(request.getContent());
        post.setVisibility(request.getVisibility());

        Post updatedPost = postRepository.save(post);

        return mapToPostResponse(updatedPost, "Post updated successfully");
    }


    public String deletePost(Long id) {

        if (!postRepository.existsById(id)) {
            throw new PostNotFoundException("Post not found with ID: " + id);
        }

        postRepository.deleteById(id);

        return "Post deleted successfully";
    }


    @Transactional
    public String deletePostsByAuthor(Long authorId) {

        if (!authorRepository.existsById(authorId)) {
            throw new AuthorNotFoundException("Author not found with ID: " + authorId);
        }

        postRepository.deleteByCreatedById(authorId);

        return "All posts by author deleted successfully";
    }


    @Transactional
    public String deletePostsByPeriod(LocalDateTime startDate, LocalDateTime endDate) {

        postRepository.deleteByCreatedAtBetween(startDate, endDate);

        return "Posts deleted successfully for the given period";
    }


    private PostRes mapToPostResponse(Post post, String message) {

        return PostRes.builder()
                .message(message)
                .title(post.getTitle())
                .content(post.getContent())
                .visibility(post.getVisibility())
                .createdAt(post.getCreatedAt())
                .createdBy(post.getCreatedBy().getFullName())
                .build();
    }
}
