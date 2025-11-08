package dao;

import de.modul3Quest.entities.Rental;
import org.hibernate.SessionFactory;

public class RentalDAO extends GenericDAO<Rental>{

    public RentalDAO(SessionFactory sessionFactory) {
        super(Rental.class, sessionFactory);
    }
}
