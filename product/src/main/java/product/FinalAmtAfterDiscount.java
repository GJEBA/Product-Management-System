package product;

import jakarta.persistence.*;

public class FinalAmtAfterDiscount {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
	EntityManager em=emf.createEntityManager();
	product p=em.find(product.class,1);
	double final_price=0;
	if(p!=null) {
		double dis=p.getDiscount();
		double price=p.getPrice();
		final_price=price-((price*dis)/100);
		}
	System.out.println("Final Price after Discount is= "+final_price);
}
}