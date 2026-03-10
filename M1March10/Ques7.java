package M1March10;

public class Ques7 {
    static String removeDuplicates(String s){
        String result="";
        for(int i=0;i<s.length();i++){
            if(result.indexOf(s.charAt(i))==-1) result+=s.charAt(i);
        }
        return result;
    }
    static void main(String[] args) {
        System.out.print(removeDuplicates("CsharpstarZ"));
    }
}
