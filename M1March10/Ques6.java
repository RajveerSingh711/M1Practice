package M1March10;

public class Ques6 {
    static int countPalindrome(String s,int n){
        String words[]=s.split("\\s+");
        int cnt=0;
        for(String word:words){
            StringBuilder sb=new StringBuilder(word);
            if(word.equals(sb.reverse().toString())) cnt++;
        }
        return cnt;
    }
    static void main(String[] args) {
        String s="This is new level Wow But lol";
        System.out.print(countPalindrome(s,s.length()));
    }
}
