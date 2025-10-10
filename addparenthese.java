//https://leetcode.com/problems/different-ways-to-add-parentheses
import java.util.*;
class addparenthese {
     public List<Integer> diffWaysToCompute(String expression) {
        LinkedList<Integer> ways=new LinkedList<>();
      if (expression.chars().allMatch(Character::isDigit)) {
            ways.add(Integer.parseInt(expression));
            return ways;
        }
        for(int i=0;i<expression.length();i++)
        {
           char ch=expression.charAt(i);
            if(Character.isDigit(ch)) continue;

            List<Integer> left=diffWaysToCompute(expression.substring(0, i));
            List<Integer> right=diffWaysToCompute(expression.substring(i+1));

            for(int l:left){
                for(int r:right){
                    int solve=0;
                    switch(ch){
                        case '+': solve=l+r; break;
                        case '-': solve=l-r; break;
                        case '*': solve=l*r; break;
                    }
                    ways.add(solve);
                }
            }
         }  
         return ways;
  }

  public static void main(String[] args) {
      addparenthese obj=new addparenthese();
         System.out.println(Arrays.toString(obj.diffWaysToCompute("2*3-4*5").toArray()));
  }
}     