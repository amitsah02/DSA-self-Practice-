package ARRAYs;
import java.util.*;
public class subtract {
   public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
    // input Size of array 
    System.out.println("Enter Size of array ");
     int n = sc.nextInt();
     
// declare Arrays
     int arr1[] = new int[n];
     int arr2[] = new int[n];
     int diff[] = new int[n];

     // input arr1 
     System.out.println("Enter arr1 Elements ");
     for(int i = 0; i<n; i++ ){
      arr1[i] = sc.nextInt();
     }

     // input arr2 
     System.out.println("Enter arr2 Elements");
     for( int i = 0; i<n; i++){
        arr2[i] = sc.nextInt();
     }
     // subtract arrays 
     for(int i=0; i<n; i++){
        diff[i] = arr1[i] - arr2[i];
     }

     // resultant after Subtraction of array 
     System.out.println("resultant after Subtraction of array ");
     for(int i = 0; i<n; i++ ){
        System.out.print(diff[i] + " ");
     }
     sc.close();

   } 
}
