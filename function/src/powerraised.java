import java.util.Scanner;
public class powerraised {
    public static double power(int x,int y){
        int p=1;
        for(int i=1;i<=y;i++){
            p=x*p;
        }
        return p;
    }
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number:");
        int x= sc.nextInt();
        System.out.println("enter the another number:");
        int n=sc.nextInt();
        double result=power(x,n);
        System.out.println(result);

    }
}
