package dao;

import de.modul3Quest.entities.Category;
import org.hibernate.SessionFactory;

public class CategoryDAO extends GenericDAO<Category> {

    public CategoryDAO(SessionFactory sessionFactory) {
        super(Category.class, sessionFactory);
    }
}
