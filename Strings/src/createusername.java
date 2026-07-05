
import java.util.Scanner;
public class createusername {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the valid email-id:");
        String email=sc.nextLine();
        String username=" ";
        int i=0;
        while (email.charAt(i)!='@'){
            username+=email.charAt(i);
            i++;
        }
        System.out.println(username);

    }
}
