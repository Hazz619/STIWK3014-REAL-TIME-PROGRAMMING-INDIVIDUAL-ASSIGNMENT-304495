package Ass2;

public class PaymentCalculator {
    public static void main(String[] args) {
        try {
            Product laptop = new Electronics("Laptop", 2500.00, "Asus", 36);
            laptop.calculateDiscount();
            ((Electronics)laptop).addOnWarrantyFee(200);
            System.out.println(laptop);

            Product ipad = new Electronics("iPad", 1700.00, "Apple",24);
            ipad.calculateDiscount();
            ((Electronics)ipad).addOnWarrantyFee(100);
            System.out.println(ipad);

            Product ketchup = new Groceries("Ketchup", 8.00, "Condiments","7/1/2026");
            ketchup.calculateDiscount();
            ((Groceries)ketchup).addOnShippingFee("Weekdays");
            System.out.println(ketchup);

            Product milkPowder = new Groceries("Milk Powder", 45.00, "Milk","26/6/2026");
            milkPowder.calculateDiscount();
            ((Groceries)milkPowder).addOnShippingFee("Weekend");
            System.out.println(milkPowder);

        }catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }catch (Exception e){
            System.out.println("Error occurs");
        }finally{
            System.out.println("THANK YOU!SEE YOU AGAIN!");
            System.out.flush();
        }
    }//main

}
