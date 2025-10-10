//https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/
import java.util.*;
class findfirstAndlastIndex {
    int n;
    int [] a;
    int target;
    //Parameterized Constructor
    public findfirstAndlastIndex(int x,int t){
        n=x;
        target=t;
        a=new int[n];
    }
    void readarray(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Element of the array");
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
    }
    int[] search(int[] a,int target){
        int start=findstart(a,target);
        int end=findend(a,target);

        return new int[]{ start,end};
    }

    
    int findstart(int[] a,int target){
        int left=0;
        int right=n-1;
        int index=-1;

        while(left<=right){
            int mid=left+(right-left)/2;
         if (a[mid]>=target){
             right=mid-1;
         } else {
            left=mid+1;
         }
         if(a[mid]==target){
            index=mid;
         }
    }
    return index;
}
int findend(int[] a,int target) {
        int left=0;
        int right=n-1;
        int index=-1;

        while(left<=right){
            int mid=left+(right-left)/2;
         if (a[mid]<=target    ){
            left=mid+1;
         } else {
            left=mid-1;
         }
         if(a[mid]==target){
            index=mid;
         }
    }
    return index;
}
 void output(){
    System.out.println("OUTPUT:");
    int[] ans=search(a, target);
    System.out.println(Arrays.toString(ans));
 }

 public static void main(String[] args) {
     Scanner sc=new Scanner (System.in);
     System.out.println("Enter the size of the array:");
        int x = sc.nextInt();

     System.out.println("Enter Target:");
     int y=sc.nextInt();


     findfirstAndlastIndex obj=new findfirstAndlastIndex(x,y);
     obj.readarray();
     obj.output();
 }
}