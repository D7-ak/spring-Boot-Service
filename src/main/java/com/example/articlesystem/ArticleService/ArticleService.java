package com.example.articlesystem.ArticleService;

import com.example.articlesystem.ArticleModel.Article;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;

@Service
public class ArticleService {
    ArrayList<Article> articles = new ArrayList<>();

    public ArrayList<Article> getArticles() {
        return articles;
    }

    public void addArticles(Article article){
        this.articles.add(article);
    }

    public boolean updateArticle(String id,Article article){
        for(int i =0;i<this.articles.size();i++){
            if(this.articles.get(i).getId().equals(id)){
                this.articles.set(i,article);
                return true;
            }
        }
        return false;
    }

    public boolean deleteArticle(String id){
        for(int i =0;i<this.articles.size();i++){
            if(this.articles.get(i).getId().equals(id)){
                this.articles.remove(i);
                return true;
            }
        }
        return false;
    }

    public boolean publishArticle(String id){
        for(int i =0;i<this.articles.size();i++){
            if(this.articles.get(i).getId().equals(id)){
                this.articles.get(i).setPublishDate(LocalDate.now());
                this.articles.get(i).setPublished(true);
                return true;
            }
        }
        return false;
    }

    public ArrayList<Article> getAllPublished(){
        ArrayList<Article> allPublished = new ArrayList<>();
        for(Article a:this.articles){
            if(a.isPublished()){
                allPublished.add(a);
            }
        }
        return allPublished;
    }

    public ArrayList<Article> getByCategory(String category){
        ArrayList<Article> getByCategory = new ArrayList<>();
        for(Article a:this.articles){
            if(a.getCategory().equals(category)){
                getByCategory.add(a);
            }
        }
        return getByCategory;
    }

}
