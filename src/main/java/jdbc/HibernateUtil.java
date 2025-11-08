package jdbc;

import dao.*;
import de.modul3Quest.entities.*;
import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.cfg.Environment;
import org.hibernate.cfg.JdbcSettings;
import java.util.Properties;


public class HibernateUtil {

    private final SessionFactory sessionFactory;

    private final ActorDAO actorDAO;
    private final AddressDAO addressDAO;
    private final CategoryDAO categoryDAO;
    private final CityDAO cityDAO;
    private final CountryDAO countryDAO;
    private final CustomerDAO customerDAO;
    private final FilmDAO filmdao;
    private final FilmTextDAO filmTextDAO;
    private final InventoryDAO inventoryDAO;
    private final LanguageDAO languageDAO;
    private final PaymentDAO paymentDAO;
    private final RentalDAO rentalDAO;
    private final StaffDAO staffDAO;
    private final StoreDAO storeDAO;

    private HibernateUtil() {
        Properties properties = new Properties();
        properties.setProperty(JdbcSettings.JAKARTA_JDBC_DRIVER, "com.p6spy.engine.spy.P6SpyDriver");
        properties.setProperty(JdbcSettings.JAKARTA_JDBC_URL, "jdbc:p6spy:mysql://localhost:3306/movie");
        properties.setProperty(JdbcSettings.JAKARTA_JDBC_USER, "root");
        properties.setProperty(JdbcSettings.JAKARTA_JDBC_PASSWORD, ",L1u2s3i4e5");

        properties.setProperty(Environment.DIALECT, "org.hibernate.dialect.MySQLDialect");
        properties.setProperty(Environment.HBM2DDL_AUTO, "validate");
        properties.setProperty(Environment.CURRENT_SESSION_CONTEXT_CLASS, "thread");

        sessionFactory = new Configuration()
                .setProperties(properties)
                .addAnnotatedClass(Film.class)
                .addAnnotatedClass(Address.class)
                .addAnnotatedClass(Language.class)
                .addAnnotatedClass(Category.class)
                .addAnnotatedClass(Actor.class)
                .addAnnotatedClass(City.class)
                .addAnnotatedClass(Country.class)
                .addAnnotatedClass(Customer.class)
                .addAnnotatedClass(FilmText.class)
                .addAnnotatedClass(Inventory.class)
                .addAnnotatedClass(Payment.class)
                .addAnnotatedClass(Rental.class)
                .addAnnotatedClass(Staff.class)
                .addAnnotatedClass(Store.class)
                .buildSessionFactory();

        actorDAO = new ActorDAO(sessionFactory);
        addressDAO = new AddressDAO(sessionFactory);
        categoryDAO = new CategoryDAO(sessionFactory);
        cityDAO = new CityDAO(sessionFactory);
        countryDAO = new CountryDAO(sessionFactory);
        customerDAO = new CustomerDAO(sessionFactory);
        filmdao = new FilmDAO(sessionFactory);
        filmTextDAO = new FilmTextDAO(sessionFactory);
        inventoryDAO = new InventoryDAO(sessionFactory);
        languageDAO = new LanguageDAO(sessionFactory);
        paymentDAO = new PaymentDAO(sessionFactory);
        rentalDAO = new RentalDAO(sessionFactory);
        staffDAO = new StaffDAO(sessionFactory);
        storeDAO = new StoreDAO(sessionFactory);
    }

    private Customer createCustomer() {
        try(Session session = sessionFactory.getCurrentSession()) {
            session.beginTransaction();

            Store store = storeDAO.getItems(0, 1).get(0);

            City city = cityDAO.getByName("Aden");

            Address address = new Address();
            address.setAddress("Main street");
            address.setDistrict("west");
            address.setCity(city);
            address.setPhone("112233");
            addressDAO.save(address);

            Customer customer = new Customer();
            customer.setFirstName("John");
            customer.setLastName("Johnson");
            customer.setEmail("john.j.johnson@jj.com");
            customer.setAddress(address);
            customer.setActive(true);
            customer.setStore(store);
            customerDAO.save(customer);

            session.getTransaction().commit();
            return customer;
        }
    }

    public static void main(String[] args) throws Exception {
        HibernateUtil hi = new HibernateUtil();
        Customer customer = hi.createCustomer();
        hi.close();
//        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/movie", "root", ",L1u2s3i4e5");
//        Statement st = conn.createStatement();
//        ResultSet results = st.executeQuery("select film_id from film");
//
//        while (results.next()) {
//            Short id = results.getShort(1);
//            System.out.println(id);
//        }
//        conn.close();
    }

    public void close() {
        sessionFactory.close();
    }
}
