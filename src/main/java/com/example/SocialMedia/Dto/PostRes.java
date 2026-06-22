package com.example.SocialMedia.Dto;

import com.example.SocialMedia.Model.VisibilityEnum;
import lombok.*;

import java.time.LocalDateTime;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PostRes {


    private String message;

    private String title;

    private String content;

    private VisibilityEnum visibility;

    private LocalDateTime createdAt;

    private String createdBy;
}