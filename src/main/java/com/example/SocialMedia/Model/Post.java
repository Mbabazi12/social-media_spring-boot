package com.example.SocialMedia.Model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "posts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false)
    private String title;


    @Column(
            nullable = false,
            columnDefinition = "TEXT"
    )
    private String content;


    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private VisibilityEnum visibility = VisibilityEnum.PUBLIC;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "author_id",
            nullable = false
    )
    private Author createdBy;


    private LocalDateTime createdAt;


    @PrePersist
    public void setCreationDate() {
        this.createdAt = LocalDateTime.now();
    }
}