package ARRAYs;
import java.util.*;
public class subtractTwoD {
 public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
     //input row and column of matrix
     System.out.println("Enter row and column of matrix");
     int n = sc.nextInt();
    int m = sc.nextInt();
  

// declare Arrays 

int arr1[][] = new int[n][m];
int arr2[][] = new int[n][m]; 
int diff[][] = new int[n][m];

//enter Array1 Elements 
System.out.println("Enter Element of Arr1");
for(int i = 0; i<n; i++){
    for(int j = 0; j<m; j++){
    arr1[i][j] = sc.nextInt();
}
}
//enter Array2 Elements 
System.out.println("Enter Element of Arr2");
for(int i = 0; i<n; i++){
    for(int j = 0; j<m; j++){
    arr2[i][j] = sc.nextInt();
}
}
//Subtract Matrix 

for(int i = 0; i<n; i++){
    for(int j = 0; j<m; j++){
    diff[i][j] = arr1[i][j] - arr2[i][j];
}
}
// Output Results
System.out.println("Results after Substraction");
for(int i = 0; i<n; i++){
    for(int j = 0; j<m; j++){
    System.out.print(diff[i][j] +" ");
}
System.out.println();
}
sc.close();
 }   
}
