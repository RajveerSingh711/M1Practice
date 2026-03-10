package M1March10;

public class Ques3 {
    public static String helper(String s){
        StringBuilder sb=new StringBuilder();
        int cnt=0;
        for(char c:s.toCharArray()){
            if(c=='1') cnt++;
            else{
                sb.append((char)('A'+(cnt-1)));
                cnt=0;
            }
        }
        sb.append((char)('A'+(cnt-1)));
        return sb.toString();
    }
    static void main(String[] args) {
        System.out.print(helper("111011110110101111111"));
    }
}
