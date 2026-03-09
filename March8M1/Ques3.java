package March8M1;

/*The function accepts string `str` of size `n` as an argument. Implement the function which returns 1 if given string `str` is valid
password else 0.
str is a valid password if it satisfies the below conditions.
* At least 4 characters
* At least one numeric digit
* At least one Capital Letter
* Must not have space or slash (/)
* Starting character must not be a number
Assumption:
Input string will not be empty.
Example:
Input 1:
aA1_67
Input 2:
a987 abc012
Output 1:
1
Output 2:
0
 */

public class Ques3 {
    public static int validPassword(String s){
        String pattern="^(?=.*[0-9])(?=.*[A-Z])[^[0-9] /][^ /]{3,}$";
        if(s.matches(pattern)) return 1;
        return 0;
    }
    public static void main(String[] args){
        String s1="aA1_67";
        String s2="a987 abc012";
        System.out.println(validPassword(s1));
        System.out.println(validPassword(s2));
    }
}
