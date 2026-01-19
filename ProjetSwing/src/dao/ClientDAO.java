package dao;

import metier.*;
import java.util.List;
public interface ClientDAO extends InterfaceDAO<Client> {
     void add(Client object);

    // Méthode pour supprimer un objet
    void delete(Client  object);

    // Méthode pour mettre à jour un objet
    void update(Client object);

    // Méthode pour récupérer tous les objets
    List<Client> getAll();

    // Méthode pour récupérer un objet par son identifiant
    Client getById(int id);
}
