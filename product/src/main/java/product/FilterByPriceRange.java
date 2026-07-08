package product;

import java.util.*;

import jakarta.persistence.*;
public class FilterByPriceRange {
	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter Starting price range:");
	double st=sc.nextDouble();
	System.out.println("Enter Ending price range:");
	double end=sc.nextDouble();
	
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
	EntityManager em=emf.createEntityManager();
	
	Query q=em.createQuery("select p1 from Product p1 where price between ?1 and ?2");
	q.setParameter(1, st);
	q.setParameter(2, end);
	List<product>list=q.getResultList();
	if(!list.isEmpty()) {
	for(product i:list) {
		System.out.println(i);
	}
	}
	else {
		System.out.println("No Product Found Within the price range");
	}
}
}