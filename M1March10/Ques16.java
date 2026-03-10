package M1March10;

public class Ques16 {
    static void main(String[] args) {
        int arr[]={1,-2,3,-4,5,6};
        int cnt=0;
        for(int num:arr) if(num>=0) cnt++;
        if(cnt%2==0) cnt=cnt/2-1;
        else cnt=cnt/2;
        int j=0;
        for(int num:arr) if(num>=0){
            if(j==cnt){
                System.out.print(num);
                break;
            }
            j++;
        }
    }
}
