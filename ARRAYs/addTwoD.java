package ARRAYs;
import java.util.*;
public class addTwoD {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // input Size of Matrix 
        System.out.println("Enter n and m :");
        int n =sc.nextInt();
         int m = sc.nextInt();

     // Declare  Arrays 
     int arr1[][] = new int[n][m];
     int arr2[][] = new int[n][m];
     int sum[][]= new int[n][m];

     //input 1st Matrix 
     System.out.println("Enter arr1 Elements:");
     for(int i = 0; i<n; i++ ){
        for(int j =0; j<m; j++){
            arr1[i][j] = sc.nextInt();
        }
     }

     // input 2nd Matrix
     System.out.println("Enter arr2 Elements:");
     for(int i = 0; i< n ; i++ ){
        for (int j = 0 ; j<m ; j++ ){
            arr2[i][j] = sc.nextInt();
        }
     }

     // add Matrices 
     for(int i = 0; i< n ; i++ ){
        for (int j = 0 ; j<m ; j++ ){
            sum[i][j] = arr1[i][j] + arr2[i][j];
        }
     }

  // output result
  System.out.println(" Result  after addition");
  for(int i = 0; i<n; i++){
    for(int j = 0; j<m; j++){
 System.out.print(sum[i][j] + " ");
    }
    System.out.println();
  }
        sc.close();

    }
}
