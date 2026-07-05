import java.util.*;
public class cobinedarrayelement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of array string:");
        int size = sc.nextInt();
        String name[] = new String[size];
        int total_lenght = 0;
        for (int i = 0; i < size; i++) {
            name[i] = sc.next();
            total_lenght += name[i].length();



        }
        System.out.println(total_lenght);

    }
}
