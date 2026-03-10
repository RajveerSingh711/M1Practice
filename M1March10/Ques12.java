package M1March10;

public class Ques12 {
    static int missingNumber(int arr[]){
        int n=arr.length+1;
        int sum=(n*(n+1))/2;
        for(int num:arr) sum-=num;
        return sum;
    }
    static void main(String[] args) {
        int arr[]={1,2,4,6,3,7,8};
        System.out.print(missingNumber(arr));
    }
}
