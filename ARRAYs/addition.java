package ARRAYs;
import java.util.*;

public class addition {
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);

    // input Size of array 
    System.out.println("Enter Size of array");
    int n = sc.nextInt();

    // Declare Size of arrays 

       int arr1[] = new int[n];
       int arr2[] = new int[n];
       int sum[]  = new int[n];

       // input elements of arr1
       System.out.println("Enter 1st element of array");
       for(int i = 0; i<n; i++){
        arr1[i] = sc.nextInt();
       }
       // input elements of arr2
       System.out.println("Enter 2nd element of array");
       for(int i=0; i<n; i++ ){
        arr2[i] = sc.nextInt();
       }
       // add array
       for(int i=0; i<n; i++ ){
        sum[i] = arr1[i] + arr2[i];
       }
       // print resultant array
       System.out.println("Resultant Array after addition ") ;
       for(int i = 0; i<n ; i++ ){
       System.out.print(sum[i] +" ");
       }
       sc.close();
    }
}
