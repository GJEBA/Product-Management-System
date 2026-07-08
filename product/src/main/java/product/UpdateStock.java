package product;
import java.util.*;
import jakarta.persistence.*;
public class UpdateStock {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter id:");
	int id=sc.nextInt();
	
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	product p=em.find(product.class,id);
	if(p!=null) {
		p.setStock("40");   // ✅ pass as String
		et.begin();
		em.merge(p);
		et.commit();
		System.out.println("Stock Data Updated");
	}else {
		System.out.println("Data Not Found");
	}
}
}