package M1March10;

public class Ques13 {
    static String helper(String s){
        int up=0,lower=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isUpperCase(ch)) up++;
            else lower++;
        }
        if(up>lower) return s.toUpperCase();
        else if(lower>up) return s.toLowerCase();
        return s;
    }
    static void main(String[] args) {
        String s="HeLlo";
        System.out.print(helper(s));
    }
}
