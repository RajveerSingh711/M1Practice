package M1March10;

public class Ques15 {
    static String helper(String s){
        if(s.length()<=10) return s;
        StringBuilder sb=new StringBuilder();
        sb.append(s.charAt(0)).append(s.length()-2).append(s.charAt(s.length()-1));
        return sb.toString();
    }
    static void main(String[] args) {
        System.out.print(helper("localization"));
    }
}
