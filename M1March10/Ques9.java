package M1March10;

public class Ques9 {
    static String caeserCipherEncrypt(String s){
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch-'a'<3) sb.append((char)('x'+(ch-'a')));
            else sb.append((char)(ch-3));
        }
        return sb.toString();
    }
    static void main(String[] args) {
        String s="anrfzh";
        System.out.print(caeserCipherEncrypt(s));
    }
}
