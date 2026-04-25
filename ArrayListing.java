// import java.util.ArrayList;

// class Product{
//   private    String namePro;
//     private double pricePro;

//       public Product(String namePro , double pricePro){
//                this.namePro = namePro;
//                this.pricePro = pricePro;
//       }
//       public  String getName(){
//         return namePro;
//       }
//       public  double getPrice(){
//         return  pricePro;
//       }
//       @Override
//       public String toString(){
//         return namePro + " - ₹" + pricePro;
//       }
// }
//     // service layer
//     class OrderService{
//         private ArrayList<Product> cart = new ArrayList<>();
          
//         public void addProduct(Product product){
//             cart.add(product);
//             System.out.println(product.getName() + "added to cart");
        
//         }
//          //  Access by index
//          public void  showFirstProduct(){
//             System.out.println("First Product: " + cart.get(0));
//          }
//        // Iterate the products
//        public  void  showCart(){
//         System.out.println("\nCart Items:");
//         for (Product product :cart) {
//                System.out.println(product); 
//         }
//        }

//         // Calculation total
//         public  double calculateTotal(){
//             double total = 0;
//             for(Product product :cart){
//                 total += product.getPrice();
//             }
//             return total;
//         }
//         //remove items
//         public void  removeItem(int index){
//                    cart.remove(index);
//         }
//     }

//     public class ArrayListing{
//         public static void main(String[] args) {
//             OrderService orderService = new OrderService();
//             // Adding products
//             Product p1 = new Product("laptop",4000);
//             Product p2 = new Product("PenDrive",2000);
//             Product p3 = new Product("Drive",20000);
//             orderService.addProduct(p1);
//             orderService.addProduct(p2);
//              orderService.addProduct(p3);

//              orderService.showCart();
//              orderService.showFirstProduct();
//              orderService.removeItem(1);
            


//         }
//     }