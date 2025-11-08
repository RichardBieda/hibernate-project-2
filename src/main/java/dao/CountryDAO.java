package dao;

import de.modul3Quest.entities.Country;
import org.hibernate.SessionFactory;

public class CountryDAO extends GenericDAO<Country>{

    public CountryDAO(SessionFactory sessionFactory) {
        super(Country.class, sessionFactory);
    }
}
