package dao;

import de.modul3Quest.entities.Store;
import org.hibernate.SessionFactory;

public class StoreDAO extends GenericDAO<Store>{

    public StoreDAO(SessionFactory sessionFactory) {
        super(Store.class, sessionFactory);
    }
}
