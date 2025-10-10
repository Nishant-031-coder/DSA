//https://www.geeksforgeeks.org/dsa/sort-a-stack-using-recursion/

import java.util.*;
class sorttstackinrecursion{
       // Insert element into sorted stack
      void Insert(Stack<Integer> st,int x){
              // If stack is empty or
        // top element is smaller, push x
        if(st.isEmpty() || x>=st.peek()){
            st.push(x);
            return;

        }
int top=st.pop();
        Insert(st,x);
        st.push(top);
      }
      void SortedInsert(Stack<Integer>st){
          if(st.isEmpty()) return;
          int top=st.pop();
        SortedInsert(st);
        Insert(st,top);
      }
      public static void main (String[] agrs){
        sorttstackinrecursion obj=new sorttstackinrecursion();
        Stack<Integer> st=new Stack<>();
        st.push(-1);
        st.push(22);
        st.push(23);

        obj.SortedInsert(st);
        while(!st.isEmpty()){
            System.out.println(st.pop());
        }
      }
}
