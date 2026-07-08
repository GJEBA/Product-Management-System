package product;

import jakarta.persistence.*;
import java.util.*;
public class FetchAll {

	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		
		Query q=em.createQuery("select p1 from Product p1");
		List<product> list=q.getResultList();
	    for(product p:list) {
	    	System.out.println(p);
	    }
		
	}
}