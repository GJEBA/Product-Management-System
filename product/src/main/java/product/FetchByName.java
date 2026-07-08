package product;

import java.util.List;
import java.util.Scanner;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class FetchByName {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter name:");
		String name=sc.nextLine();
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("product");
		EntityManager em=emf.createEntityManager();
		
		Query q=em.createQuery("select p1 from Product p1 where p1.name=?1");
		q.setParameter(1,name);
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