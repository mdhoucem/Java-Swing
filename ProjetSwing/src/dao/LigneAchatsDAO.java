
package dao;
import metier.*;
import java.util.List; 
/**
 *
 * @author GIGABYTE
 */
public interface LigneAchatsDAO extends InterfaceDAO<LigneAchats> {
   void add(LigneAchats object);

    // Méthode pour supprimer un objet
    void delete(LigneAchats object);

    // Méthode pour mettre à jour un objet
    void update(LigneAchats  object);

    // Méthode pour récupérer tous les objets
    List<LigneAchats> getAll() ;

    // Méthode pour récupérer un objet par son identifiant
    LigneAchats  getById(int id);
    
    List<LigneAchats> getAllById(int codeBonAchat);
    
    public LigneAchats getById(int codeBonAchat, int codeArticle);
}
