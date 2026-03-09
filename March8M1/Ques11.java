package March8M1;

/*Problem Statement
You are given a function,
Void *ReplaceCharacter(Char str[], int n, char ch1, char ch2);
by 'ch2' and all occurrences of 'ch2' in original string are replaced by 'ch1'.
Assumption: String Contains only lower-case alphabetical letters.
Note:
* Return null if string is null.
* If both characters are not present in string or both of them are same, then return the string unchanged.
Example:
* Input:
* Str: apples
* ch1:a
* ch2:p
* Output:
* paales
Explanation:
'A' in original string is replaced with 'p' and 'p' in original string is replaced with 'a', thus output is paales.
 */

public class Ques11 {
    public static void main(String[] args){
        String str="apples";
        char ch1='a';
        char ch2='p';
        StringBuilder sb=new StringBuilder();
        for(char ch:str.toCharArray()){
            if(ch==ch1) sb.append(ch2);
            else if(ch==ch2) sb.append(ch1);
            else sb.append(ch);
        }
        System.out.print(sb.toString());
    }
}
