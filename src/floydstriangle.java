public class floydstriangle {
    public static void main(String[] args) {
        int n=4;
        int m=4;
        int x=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<=i;j++){
                int  y=x+1;
                System.out.print(y+" ");
                x=y;
            }
            for(int k=i+1;k<m;k++){
                System.out.print(" ");
            }
            System.out.println();
        }
    }
}
