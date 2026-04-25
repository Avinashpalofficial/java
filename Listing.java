// import java.util.ArrayList;
// import java.util.List   ;

// class Product{
//    private  String name;
//    private  double price;

//     public Product(String name, double price){
//                   this.name=name;
//                   this.price=price;
    
//     }
//            public String getName(){
//             return name;
//            }
//            public double getPrice(){
//             return price;
//            }
//             @Override
//     public String toString(){
//         return name + " - ₹" + price;
//     }
// }

// class  OrderService{
//       private List<Product> cart = new ArrayList<>();

//       public void addProduct(Product product){
//             cart.add(product);
//             System.out.println(product.getName() + "added to cart");
//       }
//      public void  removeProduct(String productName){
//         cart.removeIf(
//             product->product.getName().equals(productName)
//         );
//         System.out.println(productName + "removed from cart");
//      }
     

//     public void showCart(){
//         System.out.println("cart Items:");
//         for(Product product: cart){
//             System.out.println(product);
// }
//     }


//      public double  calculateTotal(){
//         double total = 0.0;
//         for(Product product: cart){
//             total += product.getPrice();
//         }
//     return total;
// }
// }

// public class Listing{
//     public static void main(String[] args) {
//         OrderService orderService = new OrderService();

//         // Adding products
//         Product p1 = new Product("Laptop", 55000.0);
//         Product p2 = new Product("Smartphone", 15000.0);
//         Product p3 = new Product("Headphones", 2500.0);

//         orderService.addProduct(p1);
//         orderService.addProduct(p2);
//         orderService.addProduct(p3);

//         // Show cart
//         orderService.showCart();

//         // Remove a product
//         orderService.removeProduct("Smartphone");

//         // Show updated cart
//         orderService.showCart();

//         // Calculate total
//         double total = orderService.calculateTotal();
//         System.out.println("Total Bill: ₹" + total);
//     }

//     }
