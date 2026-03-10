package M1March10;

public class Ques2 {
    public static int peakInArray(int arr[],int n){
        int max=Integer.MIN_VALUE;
        for(int num:arr) max=Math.max(max,num);
        return max;
    }
    static void main(String[] args) {
        int arr[]={1,2,3,4,3,2,1};
        int n=7;
        System.out.print(peakInArray(arr,n));
    }
}
