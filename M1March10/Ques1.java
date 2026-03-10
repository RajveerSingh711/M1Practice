package M1March10;

public class Ques1 {
    public static String helper(String s,int n){
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<n;i++) sb.append(s);
        return sb.toString();
    }
    public static void main(String[] args){
        System.out.print(helper("abc",3));
    }
}
