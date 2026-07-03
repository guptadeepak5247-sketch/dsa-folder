import java.util.*;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static float avg(float x,float y,float z){
        return (x+y+z)/3;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter first number:");
        float x=sc.nextFloat();
        System.out.println("Enter second number:");
        float y= sc.nextFloat();
        System.out.println("Enter third number:");
        float z= sc.nextFloat();
        float result=avg(x,y,z);
        System.out.println(result);

    }
}