package M1March10;

import java.util.*;

public class Ques8 {
    static int[] removeDuplicates(int arr[],int n){
        Set<Integer> set=new LinkedHashSet<>();
        for(int num:arr) set.add(num);
        int arr1[]=new int[set.size()];
        int i=0;
        for(int num:set) arr1[i++]=num;
        return arr1;
    }
    static void main(String[] args) {
        int arr[]={11,11,11,13,13,20};
        int arr1[]=removeDuplicates(arr,arr.length);
        for(int num:arr1) System.out.print(num+" ");
    }
}
