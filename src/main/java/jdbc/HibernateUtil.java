package jdbc;

import de.modul3Quest.entities.*;
import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.cfg.Environment;
import org.hibernate.cfg.JdbcSettings;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Properties;


public class HibernateUtil {

    private final static SessionFactory sessionFactory;

    static  {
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
    }

    private HibernateUtil() {}

    public static void main(String[] args) throws Exception {
        try (Session session = sessionFactory.openSession()) {

        }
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
}
