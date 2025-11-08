public class productDetails {
    static void main() {
        System.out.println("*** Online Shop (Product Details)");

        //Product details
        String productName = "Soap";
        double productPrice = 18.9;
        int quantity = 100;
        boolean availability = true;

        //Printing product details
        System.out.println(productName);
        System.out.println(productPrice);
        System.out.println(quantity);
        System.out.println(availability);

        //Printing products details plus variable
        System.out.println("availability = " + availability);
        System.out.println("quantity = " + quantity);
        System.out.println("productPrice = " + productPrice);
        System.out.println("productName = " + productName);

        //Updating product Details
        productPrice = 20;
        quantity = 0;
        productName = "Milk";
        availability = false;

        //Printing information updated

        System.out.println(productName);
        System.out.println(productPrice);
        System.out.println(quantity);
        System.out.println(availability);

        //Printing information updated plus variables
        System.out.println("availability = " + availability);
        System.out.println("quantity = " + quantity);
        System.out.println("productPrice = " + productPrice);
        System.out.println("productName = " + productName);


    }
}
