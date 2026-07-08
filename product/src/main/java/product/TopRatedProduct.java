package product;
import java.util.*;
import jakarta.persistence.*;

public class TopRatedProduct {
	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
		EntityManager em=emf.createEntityManager();
		
		Query q=em.createQuery("select p1 from Product p1 where p1.rating=(select max(p2.rating) from Product p2) ");
//		Query q = em.createQuery("select max(p1.rating) from Product p1");
		List<product> list=q.getResultList();
		for(product i:list) {
			System.out.println(i);
		}
	}
}