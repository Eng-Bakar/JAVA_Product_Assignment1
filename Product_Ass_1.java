package Assignments;

public class Product_Ass_1 {
    public static void main(String[] args) {

//        initialize values
        Product p1 = new Product("01", "Macbook Pro", 500, 10);
        Product p2 = new Product("02", "HP Pavilion Pro", 320, 10);
        System.out.println("--> Product 1 <--");
        display(p1);
        System.out.println("--> Product 2 <--");
        display(p2);
    }

    //    display method
    public static void display(Product prod){
        System.out.println("Product ID: " + prod.getID());
        System.out.println("Product Name: " + prod.getName());
        System.out.println("Product Price: " + prod.getPrice());
        System.out.println("Product Discount: " + prod.getDiscount());

        double priceAfterDiscount = prod.getDiuscountPrice();
        System.out.println("Price After Discount: " + priceAfterDiscount);

        double FinalPrice = prod.getFinalPriceWithVAT();
        System.out.println("Final Price after VAT: " + FinalPrice);

    }

    public static class Product{
        //        Attributes --> private sii attributes madama hadhow getMethod ay qadanayan so then getMethod marka aburesid aa publick kadhige
        String ID;
        String Name;
        double Price;
        double Discount;

        //         create parametrized constructor to initialize all attru=ibutes then
        public Product (String ID, String Name, double Price, double Discount ){
            this.ID = ID;
            this.Name = Name;
            this.Price = Price;
            this.Discount = Discount;
        }
        //         Getter Method
        public String getID(){
            return  ID;
        }
        public String getName(){
            return Name;
        }

        public double getPrice(){
            return Price;
        }

        public double getDiscount(){
            return Discount;
        }
        public double getDiuscountPrice(){
            double discountedPrice = (Price * Discount)/100;
            double newPrice = Price - discountedPrice;
            return  newPrice;
        }
        public double getFinalPriceWithVAT(){
            double priceVAT = (getDiuscountPrice() * 0.05);
            double FinalPrice = getDiuscountPrice() + priceVAT;
            return FinalPrice;
        }
    }
}
