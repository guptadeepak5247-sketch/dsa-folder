import java.util.Scanner;
public class replacestring {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the string");
        String name=sc.nextLine();
        String namecopy=" ";
        for(int i=0;i<name.length();i++){
            if(name.charAt(i)=='e'){
                namecopy+='i';
            }
            else{
                namecopy+=name.charAt(i);
            }

        }
        System.out.println(namecopy);


    }
}
