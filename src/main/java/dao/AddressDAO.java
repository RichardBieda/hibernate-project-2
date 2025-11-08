package dao;

import de.modul3Quest.entities.Address;
import org.hibernate.SessionFactory;

public class AddressDAO extends GenericDAO<Address>{

    public AddressDAO(SessionFactory sessionFactory) {
        super(Address.class, sessionFactory);
    }
}
