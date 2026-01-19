package dao;

import java.util.List;

import metier.Article;
public interface ArticleDAO extends InterfaceDAO{
    void add(Article object);
    void delete(Article object);
    void update(Article object);
    List<Article> getAll();
    Article getById(int id);
}