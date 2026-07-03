import java.util.Scanner;
public class countofpositivenegativezeroes {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number that you want to take input:");
        int n=sc.nextInt();
        int positive=0;
        int negative=0;
        int zero=0;
        for(int i=1;i<=n;i++){
            System.out.println(i+"th number");
            int a=sc.nextInt();
            if(a>0){
                positive++;

            }
            if (a < 0) {
                negative++;
            }
            if(a==0){
                zero++;
            }




        }
        System.out.println(positive);
        System.out.println(negative);
        System.out.println(zero);
    }
}
