import java.util.Scanner;

public class halfpyramidwithnumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
        for(int i=0;i<n;i++){
            for(int j=0;j<=i;j++){
                int x=j+1;
                System.out.print(x);
            }
            for(int k=i+1;k<m;k++){
                System.out.print(" ");
            }
            System.out.println();
        }
    }
}
