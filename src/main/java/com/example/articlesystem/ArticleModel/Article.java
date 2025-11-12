package com.example.articlesystem.ArticleModel;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.net.URL;
import java.time.LocalDate;
import java.util.Date;

@Data
@AllArgsConstructor
public class Article {
    @NotEmpty
    private String id;
    @NotEmpty
    @Size(max = 100,message = "title can't exceed 100 characters ")
    private String title;
    @NotEmpty
    @Size(min = 5,max = 20,message = "author must be 5-20 characters only")
    private String author;
    @NotEmpty
    @Size(min = 201,message = "content must be more than 200 characters")
    private String content;
    @NotEmpty
    @Pattern(regexp = "^(politics|sports|technology)$",message = "category must be: 'politics', 'sports' or 'technology'")
    private String category;
    @NotEmpty
    private String imageUrl;
    private boolean isPublished;
    @JsonFormat(pattern = "yyyy-MM-dd")
    @PastOrPresent
    private LocalDate publishDate;
}
