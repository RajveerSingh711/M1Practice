package M1March10;

public class Ques10 {
    static int[] helper(int arr[],int n){
        int j=0;
        for(int num:arr) if(num!=0) arr[j++]=num;
        while(j<n){
            arr[j++]=0;
        }
        return arr;
    }
    static void main(String[] args) {
        int arr[]={5,0,7,4,0,1,4,0,0,6};
        int arr1[]=helper(arr,arr.length);
        for(int num:arr1) System.out.print(num+" ");
    }
}
