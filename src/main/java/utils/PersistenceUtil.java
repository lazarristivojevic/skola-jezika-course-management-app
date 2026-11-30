package utils;

import java.util.HashMap;
import java.util.Map;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class PersistenceUtil {

    private static final EntityManagerFactory entityManagerFactory = createFactory();

    private static EntityManagerFactory createFactory() {
        Map<String, String> properties = new HashMap<>();
        properties.put("javax.persistence.jdbc.url", requiredEnv("DB_URL"));
        properties.put("javax.persistence.jdbc.user", requiredEnv("DB_USER"));
        properties.put("javax.persistence.jdbc.password", requiredEnv("DB_PASSWORD"));
        return Persistence.createEntityManagerFactory("LR_56323", properties);
    }

    private static String requiredEnv(String name) {
        String value = System.getenv(name);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Missing environment variable: " + name);
        }
        return value;
    }

    public static EntityManager getEntityManager() {
        return entityManagerFactory.createEntityManager();
    }
}
