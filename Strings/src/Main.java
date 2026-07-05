import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        String name = sc.nextLine();
//        String name1=sc.nextLine();
//        System.out.println("your name is " + name);
//        System.out.println("your second name is "+name1);
        //concatenation
        String firstname="deepak";
        String lastname="deepak";
        String fullname=firstname+" "+lastname;
        System.out.println(fullname);
        System.out.println(fullname.length());
        if(firstname==lastname){
            System.out.println("Strings are equal");
        }
        else{
            System.out.println("strings are not equal");
        }
        for(int i=0;i<fullname.length();i++){
            System.out.println(fullname.charAt(i));
        }
        if(firstname.compareTo(lastname)==0){
            System.out.println("equal strings");
        }
        //substring
        String senternce=fullname.substring(4,7);
        System.out.println(senternce);
        System.out.println(fullname.substring(2,9));

    }
}