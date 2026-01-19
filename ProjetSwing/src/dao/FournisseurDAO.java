package dao;


import metier.Fournisseur;
import java.util.List;

/**
 *
 * @author GIGABYTE
 */
public interface FournisseurDAO extends InterfaceDAO<Fournisseur> {
     void add(Fournisseur object);

    // Méthode pour supprimer un objet
    void delete(Fournisseur  object);

    // Méthode pour mettre à jour un objet
    void update(Fournisseur  object);

    // Méthode pour récupérer tous les objets
    List<Fournisseur > getAll();

    // Méthode pour récupérer un objet par son identifiant
    Fournisseur  getById(int id);
}