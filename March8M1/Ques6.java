package March8M1;

/*You are required to implement the following Function
The function accepts an integer sum of size length as its arguments you are required to return the sum of second largest element
from the even positions and second smallest from the odd position of given 'arr'
Assumption:
* All array elements are unique
* Treat the 0th position as even
NOTE
* Return 0 if array is empty
* Return 0, if array length is 3 or less than 3
Example
Input
arr:3 2 1 7 5 4
Output
7
Explanation
* Second largest among even position elements(1 3 5) is 3
* Second smallest among odd position element is 4
* Thus output is 3+4 = 7
Sample Input
arr:1 8 0 2 3 5 6
Sample Output
8
 */

public class Ques6 {
    public static int helper(int arr[]){
        if(arr.length<=3) return 0;
        int largest=Integer.MIN_VALUE,secondLargest=Integer.MIN_VALUE;
        int smallest=Integer.MAX_VALUE,secondSmallest=Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            if(i%2==0){
                if(arr[i]>largest){
                    secondLargest=largest;
                    largest=arr[i];
                }
                else if(arr[i]>secondLargest) secondLargest=arr[i];
            }else{
                if(arr[i]<smallest){
                    secondSmallest=smallest;
                    smallest=arr[i];
                }else if(arr[i]<secondSmallest) secondSmallest=arr[i];
            }
        }
        return secondSmallest+secondLargest;
    }
    public static void main(String[] args) {
        int arr[]={3,2,1,7,5,4};
        System.out.println(helper(arr));
    }
}
