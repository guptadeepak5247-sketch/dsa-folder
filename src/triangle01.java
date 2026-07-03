public class triangle01 {
    public static void main(String[] args) {
        int n=5;
        int m=5;
        int x=0;
        for(int i=0;i<n;i++){
            if(i%2==0){
                x=1;
            }
            for(int j=0;j<=i;j++){
                if(x==1){
                    System.out.print(1+" ");
                    x--;
                }
                else{
                    System.out.print(0+" ");
                    x++;
                }

            }
            for(int k=i+1;k<m;k++){
                System.out.print(" ");
            }
            System.out.println();
        }
    }
}
