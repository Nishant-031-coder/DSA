//https://leetcode.com/problems/combination-sum-iii
import java.util.*;
class combinationsum3 {
        public List<List<Integer>> combinationSum3(int k, int n) {
         List<List<Integer>> ans=new ArrayList<>();
         backtracking(ans,k,n,1,new ArrayList<>());
         return ans;
    }
    void backtracking( List<List<Integer>> ans,int k,int n,int start,List<Integer> temp){
        if(n<0 || temp.size()>k) return;
        if(n==0 &&temp.size()==k){
            ans.add(new ArrayList<>(temp));

        }
        for(int i=start;i<=9;i++){
            temp.add(i);
            backtracking(ans,k,n-i,i+1,temp);
            temp.remove(temp.size()-1);
        }
    }
    public static void main(String[] args) {
        combinationsum3 obj=new combinationsum3();
        int k=3;
        int n=9;
        System.out.println(Arrays.toString(obj.combinationSum3(k, n).toArray()));
    }
}