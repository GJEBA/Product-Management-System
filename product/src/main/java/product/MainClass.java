
package product;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class MainClass {
    public static void main(String[] args) {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("product");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();

        product p = new product();   // ✅ Correct class name

        p.setId(1);
        p.setName("Airpods");
        p.setBrand("Realme");
        p.setCategory("Accessories");
        p.setPrice(1500);
        p.setDiscount(5);
        p.setStock("60");   // ✅ fixed (String type)
        p.setRating(4.0);

        et.begin();
        em.persist(p);
        et.commit();

        System.out.println("Data Saved");
    }
}