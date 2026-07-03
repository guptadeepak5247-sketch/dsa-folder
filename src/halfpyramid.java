import java.util.*;
public class halfpyramid {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number of rows:");
        int n=sc.nextInt();
        System.out.print("Enter number of columns");
        int m=sc.nextInt();
        for(int i=0;i<n;i++){
            for(int j=0;j<=i;j++){
                System.out.print("*");
            }
            for(int k=i+1;k<m;k++){
                System.out.print(" ");
            }
            System.out.println();
        }
    }
}
