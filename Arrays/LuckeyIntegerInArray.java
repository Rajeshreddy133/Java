import java.util.*;
public class LuckeyIntegerInArray {
    public static int luckeyInteger(int arr[]){
        HashMap<Integer,Integer>hm=new HashMap<>();
        for(int num:arr){
            hm.put(num,hm.getOrDefault(num,0)+1);
        }
        int res=-1;
        for(Map.Entry<Integer,Integer>e:hm.entrySet()){
            int key=e.getKey();
            int val=e.getValue();
            if(key==val){
                res=key;
            }
        }
        return res;
    }
    public static void main(String[] args){
        int a[]={2,2,3,35,6,4,5,5,5,6,1,5,5};
        System.out.println(luckeyInteger(a));
    }
}
