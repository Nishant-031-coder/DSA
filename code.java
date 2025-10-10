//https://leetcode.com/problems/decode-string/description/
import java.util.*;
public class code {
   public String decodeString(String s) {
        StringBuilder cuur=new StringBuilder();
        Stack<Integer>count=new Stack<>();
        Stack<StringBuilder>res=new Stack<>();
        int k=0;
        for(char ch:s.toCharArray()){
            if(Character.isDigit(ch)){
                k=k*10+(ch-'0');

              }
                else if(ch=='['){
                    count.push(k);
                    res.push(cuur);
                    cuur=new StringBuilder();
                    k=0;
                     }
                     else if(ch==']'){
                        StringBuilder temp=cuur;
                        cuur=res.pop();
                        int time=count.pop();
                        for(int i=0;i<time;i++){
                            cuur.append(temp);
                        }
                     }
                     else{
                        cuur.append(ch);
                     }
        }
        return cuur.toString();
    }
    public static void main(String[] args) {
        code obj=new code();
        String s="54[ab6[cd]]";
        System.out.println(obj.decodeString(s));
    }
}