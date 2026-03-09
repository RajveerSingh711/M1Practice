package March8M1;

/*Instructions: You are required to write the code. You can click on compile and run anytime to check compilation/execution status.
The code should be logically/syntactically correct.
Question: Write a program in C such that it takes a lower limit and upper limit as inputs and print all the intermediate palindrome
numbers.
Test Cases:
TestCase 1:
Input :
10, 80
Expected Result:
11, 22, 33, 44, 55, 66, 77.
TestCase 2:
Input :
100,200
Expected Result:
101, 111, 121, 131, 141, 151, 161, 171, 181, 191.
 */

public class Ques17 {
    private static int reverse(int n){
        int sum=0;
        while(n>0){
            sum=sum*10+n%10;
            n/=10;
        }
        return sum;
    }
    public static void printAllPalindrome(int m,int n){
        boolean check=false;
        for(int i=m;i<=n;i++){
            if(i==reverse(i)){
                if(check) System.out.print(", ");
                System.out.print(i);
                check=true;
            }
        }
    }
    static void main(String[] args) {
        printAllPalindrome(10,80);
        System.out.println();
        printAllPalindrome(100,200);
    }
}
