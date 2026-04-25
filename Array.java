
import java.util.Scanner;

public class Array{
    public static void main(String[] args) {
            // int [] number = {1,2,3,4,5} ;
            // for(int i =0; i<5;i++) {
            //     System.out.println(number[i]);
            
            // }

            // enter numbers via user input
            int [] number = new int[5];
            Scanner sc = new Scanner(System.in);
            for(int i=0;i<number.length;i++){
                System.out.println("Enter number: ");
                number[i] = sc.nextInt();
            }
 for(int i =0; i<number.length;i++) {
    System.out.println("Outout: " + number[i]);
 }

}
}