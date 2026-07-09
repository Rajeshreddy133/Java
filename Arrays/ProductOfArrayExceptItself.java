import java.util.Scanner;
import java.util.Arrays;
public class ProductOfArrayExceptItself {
    public static int[] productExceptSelf(int[] nums) {
        int n=nums.length;
        int result[]=new int[n];
        result[0]=1;
        for(int i=1;i<n;i++){
            result[i]=result[i-1]*nums[i-1];
        }
        int sufix=1;
        for(int i=n-1;i>=0;i--){
            result[i]=result[i]*sufix;
            sufix*=nums[i];
        }
        return result;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Eneter the Size Of Array : ");
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("Enter the Elememts to Arrray : ");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int res[]=productExceptSelf(arr);
        System.out.println(Arrays.toString(res));
    }
}
