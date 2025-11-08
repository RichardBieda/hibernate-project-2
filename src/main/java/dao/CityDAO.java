package dao;

import de.modul3Quest.entities.City;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

public class CityDAO extends GenericDAO<City>{

    public CityDAO(SessionFactory sessionFactory) {
        super(City.class, sessionFactory);
    }

    public City getByName(String name) {
        Query<City> query = getCurrentSession().createQuery("from City c where c.city = :NAME", City.class);
        query.setParameter("NAME", name);
        return query.uniqueResult();
    }
}
