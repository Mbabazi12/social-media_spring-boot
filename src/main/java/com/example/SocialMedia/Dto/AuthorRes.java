package com.example.SocialMedia.Dto;

import lombok.*;

import java.time.LocalDateTime;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthorRes {

    private String message;

    private String fullName;

    private String username;

    private String email;

    private LocalDateTime createdAt;
}