import java.util.Scanner;
public class greateroftwo {
    public static void greaternumber(int a,int b){
        if(a>b){
            System.out.println(a+" is greater");
        }
        else{
            System.out.println(b+" is greater ");
        }
        return;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the first number:");
        int a=sc.nextInt();
        System.out.println("enter the second number:");
        int b=sc.nextInt();
        greaternumber(a,b);

    }
}
