package AlphabetsPatterns;
public class C{
    public static void main(String[] args){
        int n=9;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(j==0 || i==0 || (j==n-1 && (i<=n/4 || i>=3*n/4) || (i==n-1))){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
