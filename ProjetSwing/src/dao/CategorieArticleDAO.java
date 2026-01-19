package dao;

import metier.*;
import java.util.List;

/**
 *
 * @author GIGABYTE
 */
public interface CategorieArticleDAO  {
     void add(CategorieArticle object);

    // Méthode pour supprimer un objet
    void delete(CategorieArticle object);

    // Méthode pour mettre à jour un objet
    void update(CategorieArticle object);

    // Méthode pour récupérer tous les objets
    List<CategorieArticle> getAll();

    // Méthode pour récupérer un objet par son identifiant
    CategorieArticle getById(int id);
}

