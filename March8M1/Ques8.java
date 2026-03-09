package March8M1;

/*N-base notation is a system for writing numbers that uses only n different symbols, This symbols are the first n symbols from the
given notation list(Including the symbol for 0) Decimal to n base notation are (0:0, 1:1, 2:2, 3:3, 4:4, 5:5, 6:6, 7:7, 8:8, 9:9,
10:A,11:B and so on upto 35:Z)
Implement the following function
Char* DectoNBase(int n, int num):
The function accept positive integer n and num Implement the function to calculate the n-base equivalent of num and return the
same as a string
Steps:
1. Divide the decimal number by n, Treat the division as the integer division
2. Write the remainder (in n-base notation)
3. Divide the quotient again by n, Treat the division as integer division
4. Repeat step 2 and 3 until the quotient is 0
5. The n-base value is the sequence of the remainders from last to first
Assumption:
1 < n <= 36
Example
num: 718
Output
4BA
Explanation
num Divisor quotient remainder
718 12 59 10(A)
59 12 4 11(B)
4 12 0 4(4)
Sample Input
n: 21
num: 5678
Sample Output
C18
 */

public class Ques8 {
    public static String helper(int num,int n){
        StringBuilder sb=new StringBuilder();
        while(num>0){
            if(num%n<=9) sb.append(num%n);
            else sb.append((char)('A'+((num%n)-10)));
            num/=n;
        }
        return sb.reverse().toString();
    }
    static void main(String[] args) {
        int num=5678;
        int n=21;
        System.out.println(helper(num,n));
    }
}
