package com.example.articlesystem.ArticleController;
import com.example.articlesystem.ApiResponse.ApiResponse;
import com.example.articlesystem.ArticleModel.Article;
import com.example.articlesystem.ArticleService.ArticleService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/article")
@RequiredArgsConstructor
public class ArticleController {

    private final ArticleService articleService;

    @GetMapping("/get")
    public ResponseEntity<?> getArticles(){
        ArrayList<Article> getAll = articleService.getArticles();
        if(getAll.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("there is no articles yet"));
        }
        return ResponseEntity.status(200).body(getAll);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addArticles(@RequestBody @Valid Article article, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        articleService.addArticles(article);
        return ResponseEntity.status(200).body(new ApiResponse("Article added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateArticle(@PathVariable String id,@RequestBody @Valid Article article,Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        boolean isUpdated = articleService.updateArticle(id,article);
        if(!isUpdated){
            return ResponseEntity.status(400).body(new ApiResponse("article was not found"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("Article updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteArticle(@PathVariable String id){
        boolean isDeleted = articleService.deleteArticle(id);
        if(!isDeleted){
            return ResponseEntity.status(400).body(new ApiResponse("article was not found"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("Article deleted successfully"));

    }

    @PutMapping("/publish/{id}")
    public ResponseEntity<?> publishArticle(@PathVariable String id){
        boolean isPublished = articleService.publishArticle(id);
        if(!isPublished){
            return ResponseEntity.status(400).body(new ApiResponse("article was not found"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("Article published successfully"));
    }


    @GetMapping("/get-all-published")
    public ResponseEntity<?> getAllPublished(){
        ArrayList<Article> allPublished = articleService.getAllPublished();
        if(allPublished.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("no published article yet"));
        }
        return ResponseEntity.status(200).body(allPublished);
    }

    @GetMapping("/get-by-category/{category}")
    public ResponseEntity<?> getByCategory(@PathVariable String category){
        boolean matches = category.matches("^(politics|sports|technology)$");
        if(!matches){
            return ResponseEntity.status(400).body(new ApiResponse("category must be 'politics', 'sports' or 'technology"));

        }
        ArrayList<Article> byCategory= articleService.getByCategory(category);
        if(byCategory.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("no articles with category: '"+category+"' yet"));
        }
        return ResponseEntity.status(200).body(byCategory);
    }


}
