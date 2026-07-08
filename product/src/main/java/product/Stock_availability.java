package product;

import java.util.List;
import jakarta.persistence.*;

public class Stock_availability {

    public static void main(String[] args) {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
        EntityManager em = emf.createEntityManager();

        Query q = em.createQuery("SELECT p FROM Product p");
        List<product> list = q.getResultList();   // ✅ Correct type

        for (product i : list) {   // ✅ Correct type
            int stock = Integer.parseInt(i.getStock());  // ✅ Convert String → int

            if (stock > 0) {
                System.out.println(i);
            }
        }
    }
}