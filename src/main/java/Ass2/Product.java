package Ass2;

public abstract class Product {
    private String productName;
    public double price;

    public Product(String productName,double price){
        this.productName = productName;
        this.price = price;

    }//cons
    public abstract void calculateDiscount();

    public String toString(){
        return "Product Name : " + productName + "\nPrice : RM" + price + "\n";

    }//toString
}//class
