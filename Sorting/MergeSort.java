import java.util.*;
public class MergeSort {
    static void mergeSort(int arr[],int l,int r){
        if(l<r){
            int mid=(l+r)/2;

            mergeSort(arr,l,mid);
            mergeSort(arr,mid+1,r);

            merge(arr,l,mid,r);
        }
    }

    static void merge(int arr[],int l,int mid,int r){
        int n1=mid-l+1;
        int n2=r-mid;
        int lArr[]=new int[n1];
        int rArr[]=new int[n2];

        for(int i=0;i<n1;i++){
            lArr[i]=arr[l+i];
        }

        for(int i=0;i<n2;i++){
            rArr[i]=arr[mid+1+i];
        }

        int i=0;int j=0;int k=l;
        while(i<n1 && j<n2){
           if(lArr[i]>rArr[j]){
            arr[k++]=rArr[j++];
           }else{
            arr[k++]=lArr[i++];
           }
        }

        while(i<n1){
            arr[k++]=lArr[i++];
        }

        while(j<n2){
            arr[k++]=rArr[j++];
        }

    }
    public static void main(String[] args){
        int arr[]={3,4,2,4,2,6,7,8,93,7};
        System.out.println("Before Sorting : ");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        mergeSort(arr,0,arr.length-1);
        System.out.println();
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
