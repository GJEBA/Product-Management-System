package product;

import jakarta.persistence.*;
import java.util.*;
public class FetchById {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter id:");
		int id=sc.nextInt();
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
		EntityManager em=emf.createEntityManager();
		
	
		Query q=em.createQuery("select p1 from Product p1 where p1.id=?1");
		q.setParameter(1,id);
		List<product> list=q.getResultList();
		if(!list.isEmpty()) {
		for(product i:list) {
			System.out.println(i);
		}
		}
		else {
			System.out.println("Data Not Found");
		}
		
		
}
}