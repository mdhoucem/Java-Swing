package dao;

import java.util.*;

import metier.*;

public interface LigneCommandeDAO extends InterfaceDAO<LigneCommande> {
	   void add(LigneCommande object);

	    // Méthode pour supprimer un objet
	    void delete(LigneCommande object);

	    // Méthode pour mettre à jour un objet
	    void update(LigneCommande  object);

	    // Méthode pour récupérer tous les objets
	    List<LigneCommande> getAll();

	    // Méthode pour récupérer un objet par son identifiant
	    LigneCommande  getById(int id);
	    
	    List<LigneCommande> getAllById(int codeCommande);
	    
	    public LigneCommande getById(int codeCommande, int codeArticle);
	}