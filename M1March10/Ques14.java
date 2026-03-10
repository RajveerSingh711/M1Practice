package M1March10;

public class Ques14 {
    static int reverse(int n){
        int sum=0;
        while(n>0){
            sum=sum*10+n%10;
            n/=10;
        }
        return sum;
    }
    static void main(String[] args) {
        System.out.print(reverse(230));
    }
}
