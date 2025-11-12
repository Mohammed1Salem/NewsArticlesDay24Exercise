package com.examplet.sevicelayerday24exercise.Controller;

import com.examplet.sevicelayerday24exercise.ApiResponse.ApiResponse;
import com.examplet.sevicelayerday24exercise.Model.Article;
import com.examplet.sevicelayerday24exercise.Service.ArticleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/article")
@RequiredArgsConstructor
public class ArticleController {

    private final ArticleService articleService;

    @GetMapping("/get")
    public ResponseEntity<?> getArticle(){
        return ResponseEntity.status(200).body(articleService.getArticles());
    }
    @GetMapping("/get-puplished")
    public ResponseEntity<?> getPuplished (){
        return ResponseEntity.status(200).body(articleService.getPuplishedArticles());
    }
    @GetMapping("/get-category/{category}")
    public ResponseEntity<?> getCategory(@PathVariable String category){
        return ResponseEntity.status(200).body(articleService.getArticleByCategory(category));
    }
    @PostMapping("/add")
    public ResponseEntity<?> addArticle(@RequestBody @Valid Article article, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        articleService.addArticle(article);
        return ResponseEntity.status(200).body(new ApiResponse("Article added"));
    }
    @PostMapping("/add-puplished/{id}")
    public ResponseEntity<?> addPuplished(@PathVariable String id){
        return articleService.addPuplishedArticles(id) ? ResponseEntity.status(200).body(new ApiResponse("Article puplished"))
                : ResponseEntity.status(400).body(new ApiResponse("Article not found"));
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateArticle(@PathVariable String id,@RequestBody @Valid Article article, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        return articleService.updateArticle(id,article) ? ResponseEntity.status(200).body(new ApiResponse("Article updated"))
                : ResponseEntity.status(400).body(new ApiResponse("Article not found"));
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> removeArticle(@PathVariable String  id){
        return articleService.removeArticle(id) ? ResponseEntity.status(200).body(new ApiResponse("Article removed"))
                : ResponseEntity.status(400).body(new ApiResponse("Article not found"));
    }

}
