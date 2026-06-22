package com.example.SocialMedia.Dto;


import com.example.SocialMedia.Model.VisibilityEnum;
import com.example.SocialMedia.Model.VisibilityEnum;
import jakarta.validation.constraints.*;

import lombok.*;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreatePostReq {


    @Size(
            min = 10,
            max = 100,
            message = "Title must contain between 10 and 100 characters"
    )
    private String title;


    @Size(
            min = 50,
            max = 2000,
            message = "Content must contain between 50 and 2000 characters"
    )
    private String content;


    @NotNull(
            message = "Author ID is required"
    )
    private Long authorId;


    @NotNull(
            message = "Visibility cannot be null"
    )
    private VisibilityEnum visibility;
}