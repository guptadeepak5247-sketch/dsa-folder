import java.util.Scanner;
public class gcdwithloop {
    public static int GCD(int x,int y){
        int a=x;
        int b=y;
        int rem;
        while(b!=0){
            rem=a%b;
            a=b;
            b=rem;
        }
        return a;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter first number:");
        int x=sc.nextInt();
        System.out.println("enter second number:");
        int y =sc.nextInt();
        if(x<y){
            int temp=x;
            x=y;
            y=temp;
        }
        int result=GCD(x,y);
        System.out.println(result);

    }
}
