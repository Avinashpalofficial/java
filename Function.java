// public  class Function{
//     static void main() {
//         System.out.println("i got tennis");
//     }
//     public static void main(String[] args) {
//         main();
//     }
// }

// parameter passing in function

// public class Function{
//     static void  myName(String fname ,String lname){
//         System.out.println(fname + " " + lname);
//     }

//     public static void main(String[] args) {
//         myName("Avin", "Kumar");
//     }
// }

// Constructor

// public  class Function{
//        String name;
//     public  Function(String fname){
//                    name=fname;
//     }
//     public static void main(String[] args) {
//         Function f1 = new Function("Avin");
//         System.out.println(f1.name);
//     }
// }

//  Static 

// class  Car{
//     static void drive() {
//         System.out.println("The car is driving");
//     }

//     static void stop(){
//            System.out.println("The car is stopped");
//     }

// }

// public class Function {
//     public static void main(String[] args) {
//         Car.drive();
//         Car.stop();
    
//     }

// }


    //  Non static


// class  Animal{
//      String name = "Dog";
//      void  myAnimal(){
//         System.out.println("This is wild Animal");
//      }
// }

// public class Function{
//     public static void main(String[] args) {
//            Animal a1 = new Animal();
//             System.out.println(a1.name);
//             a1.myAnimal();
    
//     }
// }

    //  Nexted class  via  non static



    // class Outer{
    //      class Inner{
    //         void  myName(){
    //             System.out.println("This is inner class");
            
    //         }
    //      }
    // }

    // public  class Function{
    //     public static void main(String[] args) {
    //         Outer o1 = new Outer();
    //         Outer.Inner i1= o1.new Inner();
    //         i1.myName();
        

    //     }
    // }

//     class  Outer {
//         class Inner{
//             static void myName(){
//                 System.out.println("This is class");
//             }
//         }
//     }
//  public  class Function{
//     public static void main(String[] args) {
//         Outer.Inner.myName();
//     }
//  }
 
//  Encapsulation

//   class  Employee{
//        private   String name;
//        private int salary;
//        private int age;
//      public void set_Name(String name){
//         this.name = name;
//      }
//      public String get_Name(){
//         return  name;

//      }
//     public void set_Salary(int salary){
//         this.salary = salary;
//     }
//     public int get_Salary(){
//         return salary;
//     }
//     public void set_Age(int age){
//         this.age = age;
//     }
//     public int get_Age(){   
//         return  age;
//     }


//   }


//   public  class  Function{
//     public static void main(String[] args) {
//         Employee e1 = new Employee();
//         e1.set_Name("Avin");
//         e1.set_Salary(50000);
//         e1.set_Age(20);

//         System.out.println(e1.get_Name());
//         System.out.println(e1.get_Salary());
//         System.out.println(e1.get_Age());

//   }
// }

  //Single Level  Inheritance

//   class Animal{
//     void eat() {
//         System.out.println("This animal eats food.");
//     }
// }

// class Dog extends Animal {
//     void bark() {
//         System.out.println("The dog barks.");
//     }
// }


// public class Function {
//     public static void main(String[] args) {
//         Dog d1 = new Dog();
//         d1.eat();
//         d1.bark();
//     }

//   }

// super() keyword


