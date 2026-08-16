import java.util.*;
public class HighestFrequencyPrintFirst {
    public static void  printElements(int arr[],int n){
        HashMap<Integer,Integer>hm=new HashMap<>();
        for(int num:arr){
            hm.put(num,hm.getOrDefault(num,0)+1);
        }
        Arrays.sort(arr);
        Integer res[]=new Integer[n];
        for(int i=0;i<n;i++){
            res[i]=arr[i];
        }
        Arrays.sort(res,(a,b)->{
            int freq1=hm.get(a);
            int freq2=hm.get(b);
            if(freq1!=freq2){
                return freq2-freq1;
            }
            return b-a;
        });
        for(int i=0;i<n;i++){
            System.out.print(res[i]+" ");
        }
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        printElements(arr,n);
    }
}
