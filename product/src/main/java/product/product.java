package product;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@Setter
@Getter
@ToString

public class product {

    @Id
    private int id;
    private String name;
    private String category;
    private String stock;
    private String brand;
    private double price;
    private double rating;
    private double discount;

//    public int getId() {
//        return id;
//    }
//
//    public void setId(int id) {
//        this.id = id;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public String getCategory() {
//        return category;
//    }
//
//    public void setCategory(String category) {
//        this.category = category;
//    }
//
//    public String getStock() {
//        return stock;
//    }
//
//    public void setStock(String stock) {
//        this.stock = stock;
//    }
//
//    public String getBrand() {
//        return brand;
//    }
//
//    public void setBrand(String brand) {
//        this.brand = brand;
//    }
//
//    public double getPrice() {
//        return price;
//    }
//
//    public void setPrice(double price) {
//        this.price = price;
//    }
//
//    public double getRating() {
//        return rating;
//    }
//
//    public void setRating(double rating) {
//        this.rating = rating;
//    }
//
//    public double getDiscount() {
//        return discount;
//    }
//
//    public void setDiscount(double discount) {
//        this.discount = discount;
//    }
//
//    @Override
//    public String toString() {
//        return "Product [id=" + id + ", name=" + name + ", category=" + category +
//                ", stock=" + stock + ", brand=" + brand + ", price=" + price +
//                ", rating=" + rating + ", discount=" + discount + "]";
//    }
}