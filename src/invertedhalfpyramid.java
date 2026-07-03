import java.util.Scanner;

public class invertedhalfpyramid {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number of rows:");
        int n=sc.nextInt();
        System.out.println("Enter number of columns:");
        int m=sc.nextInt();
        for( int i=0;i<n;i++){
            for(int j=0;j<m-i;j++){
                System.out.print("*");

            }
            for(int k=0;k<i;k++){
                System.out.print(" ");
            }
            System.out.println();
        }
    }
}
