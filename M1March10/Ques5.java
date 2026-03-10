package M1March10;

public class Ques5 {
    static boolean checkAnagram(String s1,String s2){
        if(s1.length()!=s2.length()) return false;
        int freq[]=new int[26];
        for(int i=0;i<s1.length();i++){
            freq[s1.charAt(i)-'a']++;
            freq[s2.charAt(i)-'a']--;
        }
        for(int i=0;i<26;i++) if(freq[i]!=0) return false;
        return true;
    }
    static void main(String[] args) {
        String s1="build";
        String s2="dubfi";
        System.out.print(checkAnagram(s1,s2));
    }
}
