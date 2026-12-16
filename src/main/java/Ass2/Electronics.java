package Ass2;

public class Electronics extends Product{
    private String brand;
    private int warrantyMonths;

    public Electronics(String productName,double price,String brand,int warrantyMonths){
        super(productName,price);
        this.brand = brand;
        this.warrantyMonths = warrantyMonths;
    }//cons

    public void calculateDiscount(){
        if (price<1000){
            price -= price*0.1;
        }else{
            price -= price*0.2;
        }
    }//calculateDiscount

    public void addOnWarrantyFee(double warrantyFee){
     if(warrantyFee<50){
         throw new IllegalArgumentException("The warranty fee can't be less than RM50!");
     }else{
         price += warrantyFee;
     }

    }
    public String toString(){

        return super.toString() + "Brand :" + brand + "\nWarranty Month : " + warrantyMonths + "\n";

    }
}
