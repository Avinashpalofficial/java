class  Car{
    String name;
    String color;
    int speed;


    
}
 
public class  Object{
    public static void main(String[] args) {
         Car c1 = new Car();
         c1.name = "BMW";
         c1.color= "Red";
         c1.speed = 200;

         System.out.println(c1.name);
         System.out.println(c1.color);
         System.out.println(c1.speed);
    
        
    }
}