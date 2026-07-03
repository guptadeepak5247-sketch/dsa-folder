import java.util.*;
public class circumferenceofcircle {
    public static double circumference(int r){
        return 2*(3.14f)*r;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the radius:");
        int r=sc.nextInt();
        double result=circumference(r);
        System.out.println(result);
    }
}
