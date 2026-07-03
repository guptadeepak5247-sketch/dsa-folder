import java.util.Scanner;
public class greatestcommondivisor {
    public static int gcd(int x,int y){
        int rem=0;
        if(y==0){
            return x;
        }
        if (x > y) {
            rem = x % y;
        }

        return gcd(y,rem);


    }
    public static void main(String [] args){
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
        int result=gcd(x,y);
        System.out.println(result);


    }
}
