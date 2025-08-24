package ARRAYs;
import java.util.*;
public class multiplication{
 public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
     //input row and column of matrix
     System.out.println("Enter row and column of 1st  matrix");
     int n = sc.nextInt();
     int m = sc.nextInt();
     
     System.out.println("Enter columns of second matrix:");
      int p = sc.nextInt();

  

// declare Arrays 

int arr1[][] = new int[n][m];
int arr2[][] = new int[m][p]; 
int mult[][] = new int[n][p];

//enter Array1 Elements 
System.out.println("Enter Elements of Matrix 1:");
for(int i = 0; i<n; i++){
    for(int j = 0; j<m; j++){
    arr1[i][j] = sc.nextInt();
}
}
//enter Array2 Elements 
System.out.println("Enter Element of Matrix 2:");
for(int i = 0; i<m; i++){
    for(int j = 0; j<p; j++){
    arr2[i][j] = sc.nextInt();
}
}
//Matrix Multiplication

for(int i = 0; i<n; i++){
    for(int j = 0; j<p; j++){
        for(int k = 0; k<m; k++){
   mult[i][j] += arr1[i][k] * arr2[k][j];
}
}
}
// Output Results
System.out.println("Results of Matrix Multiplication:");
for(int i = 0; i<n; i++){
    for(int j = 0; j<p; j++){
    System.out.print(mult[i][j] +" ");
}
System.out.println();
}

sc.close();
 }   
}
