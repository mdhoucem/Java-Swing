package dao;

import metier.*;
import java.util.List;

/**
 *
 * @author GIGABYTE
 */
public interface CommandeClientDAO extends InterfaceDAO<CommandeClient> {
    void add(CommandeClient object);

    // Méthode pour supprimer un objet
    void delete(CommandeClient  object);

    // Méthode pour mettre à jour un objet
    void update(CommandeClient object);

    // Méthode pour récupérer tous les objets
    List<CommandeClient > getAll();

    // Méthode pour récupérer un objet par son identifiant
    CommandeClient  getById(int id);
}
