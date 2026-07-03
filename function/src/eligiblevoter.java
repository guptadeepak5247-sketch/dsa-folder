import java.util.Scanner;
public class eligiblevoter {
    public static void canvote(int age){
        if(age>=18){
            System.out.println("you are eligible to vote");
        }
        else{
            System.out.println("you are not eligible to  vote");
        }
        return;

    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the age:");
        int x=sc.nextInt();
        canvote(x);


    }
}
