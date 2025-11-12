package com.examplet.sevicelayerday24exercise.Service;

import com.examplet.sevicelayerday24exercise.Model.Article;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class ArticleService {

    ArrayList<Article> articles = new ArrayList<>();
    ArrayList<Article> puplishedArticles  = new ArrayList<>();

    public ArrayList<Article> getArticles(){
        return articles;
    }

    public ArrayList<Article> getPuplishedArticles(){
        return puplishedArticles;
    }

    public ArrayList<Article> getArticleByCategory(String category){
        ArrayList<Article> articlesByCategory = new ArrayList<>();
        for (int i = 0; i < articles.size(); i++) {
            if (articles.get(i).getCategory().equals(category)){
                articlesByCategory.add(articles.get(i));
            }
        }
        return articlesByCategory;
    }

    public void addArticle(Article article){
        articles.add(article);
    }
    public boolean addPuplishedArticles(String  id){
        for (int i = 0; i < articles.size(); i++) {
            if (articles.get(i).getId().equals(id)){
                puplishedArticles.add(articles.get(i));
                return true;
            }
        }
        return false;
    }

    public boolean updateArticle(String id,Article article){
        for (int i = 0; i < articles.size(); i++) {
            if (articles.get(i).getId().equals(id)){
                articles.set(i,article);
                return true;
            }
        }
        return false;
    }

    public boolean removeArticle(String id){
        for (int i = 0; i < articles.size(); i++) {
            if (articles.get(i).getId().equals(id)){
                articles.remove(i);
                return true;
            }
        }
        return false;
    }
}
