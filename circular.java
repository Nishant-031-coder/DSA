//https://leetcode.com/problems/find-the-winner-of-the-circular-game/
/*Queuee Concept*/
import java.util.*;
class circular{

     public int findTheWinner(int n, int k) {
        Queue<Integer> q=new LinkedList<>();
        for (int i=1;i<=n;i++){
            q.add(i);
        }
        while(q.size()>1){
            for(int i=1;i<k;i++){
               q.add(q.poll());
            }
            q.poll();
        }
        return q.peek();
    }
    public static void main(String[] args) {
        circular obj=new circular();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of people:");
        int n=sc.nextInt();
        System.out.println("Enter the step count:");
        int k=sc.nextInt();
        int winner=obj.findTheWinner(n, k);
        System.out.println("The winner is person number: " + winner);
    }
}