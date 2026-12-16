package Ass2;

public class Groceries extends Product {
    private String category;
    private String expiryDate;

    public Groceries(String productName,double price,String category,String expiryDate){
        super(productName,price);
        this.category = category;
        this.expiryDate = expiryDate;
    }
    public void calculateDiscount() {
        if (price < 30) {
            price -= price * 0.1;
        } else {
            price -= price * 0.3;
        }
    }//calculateDiscount
    public void addOnShippingFee(String orderTime){
        if(orderTime.equalsIgnoreCase("Weekdays")){
            price +=5;
        }

    }//addOnShippingFee

    public String toString(){

        return  super.toString()+ "Category :" + category + "\nExpiry Date :" + expiryDate + "\n";

    }
}
