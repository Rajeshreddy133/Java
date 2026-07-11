import java.util.Arrays;
class RelativeSortArray{
    public static int[] relativeSortArray(int[] arr1, int[] arr2) {
        int count[]=new int[1001];
        for(int num:arr1){
            count[num]++;
        }
        int index=0;
        for(int num:arr2){
            while(count[num]>0){
                arr1[index++]=num;
                count[num]--;
            }
        }
        for(int i=0;i<count.length;i++){
            while(count[i]>0){
                arr1[index++]=i;
                count[i]--;
            }
        }
        return arr1;
    }
    public static void main(String[] args){
        int arr1[]={4,5,2,4,2,5,2,6,2,6};
        int arr2[]={4,6,2,5};
        int res[]=relativeSortArray(arr1,arr2);
        System.out.println(Arrays.toString(res));
    }
}