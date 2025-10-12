//https://leetcode.com/problems/combination-sum-ii

import java.util.*;
class combinationsum2 {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> ans=new ArrayList<>();
        Arrays.sort(candidates);
        backtracking(ans,candidates,target,0,new ArrayList<>());
        return ans;
    }
    public void backtracking (List<List<Integer>> ans,int[]candidates,int target, int start,List<Integer> temp){
        if(target<0) return ;
        if(target==0){
            ans.add(new ArrayList<>(temp));
        }
        for(int i=start;i<candidates.length;i++){
           if (i > start && candidates[i] == candidates[i - 1]) continue;

            temp.add(candidates[i]);
            backtracking(ans, candidates, target-candidates[i], i+1, temp);
            temp.remove(temp.size()-1);
        }
    }

    public static void main(String[] args) {
        combinationsum2 obj=new combinationsum2();
        int[] candidates={10,1,2,7,6,1,5};
        int target=8;
        System.out.println(Arrays.toString(obj.combinationSum2(candidates, target).toArray()));
    }
}