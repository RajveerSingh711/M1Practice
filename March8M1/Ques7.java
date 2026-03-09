package March8M1;

/*Implement the following Function
def ProductSmallestPair(sum, arr)
The function accepts an integers sum and an integer array arr of size n. Implement the function to find the pair, (arr[i], arr[k])
where j=k, Such that arr[j] and arr[k] are the least two elements of array (arr[i] + arr[k] <= sum) and return the product of element
of this pair
NOTE
* Return -1 if array is empty or if n<2
* Return 0, if no such pairs found
* All computed values lie within integer range
Example
Input
sum:9
Output
2
Explanation
Pair of least two element is (2, 1) 2 + 1 = 3 < 9, Product of (2, 1) 2*1 = 2. Thus, output is 2
Sample Input
sum:4
size of Arr = 6
Arr:9 8 3 7 3 9
Sample Output -21
 */

public class Ques7 {
    public static int productSmallestPair(int arr[],int sum){
        if(arr==null || arr.length<2) return -1;
        int small=Integer.MAX_VALUE,secondSmall=Integer.MAX_VALUE;
        for(int num:arr){
            if(small>num){
                secondSmall=small;
                small=num;
            }else if(secondSmall>num) secondSmall=num;
        }
        if(secondSmall+small<=sum) return secondSmall*small;
        return 0;
    }
    public static void main(String[] args){
        int arr[]={9,8,3,7,3,9};
        int sum=4;
        System.out.println(productSmallestPair(arr,sum));
    }
}
