package M1March10;

import java.util.*;

public class Ques4 {
    static char helper(String s){
        Map<Character,Integer> map=new HashMap<>();
        for(char ch:s.toCharArray()) map.put(ch,map.getOrDefault(ch,0)+1);
        char max='0';
        int cnt1=0;
        int cnt=0;
        for(char ch:map.keySet()){
            if(map.get(ch)>cnt){
                cnt=map.get(ch);
                max=ch;
                cnt1=0;
            }else if(map.get(ch)==cnt){
                cnt1++;
            }
        }
        return (cnt1>0)?'0':max;
    }
    static void main(String[] args) {
        String s="abcccddd";
        System.out.print(helper(s));
    }
}
