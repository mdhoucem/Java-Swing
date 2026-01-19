package dao;
import metier.*;
import java.util.List;
/**
 *
 * @author GIGABYTE
 */
public interface BonAchatDAO  extends InterfaceDAO<BonAchat> {
    @Override
    void add(BonAchat object);

    @Override
    void delete(BonAchat object);

    @Override
    void update(BonAchat object);

    @Override
    List<BonAchat> getAll();

      
    /**
     *
     * @param id
     * @return
     */
    @Override
    BonAchat getById(int id);
}
