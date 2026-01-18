package Heap;
import java.util.*;

import Stack_pkg.push_Bottam;

public class add_ele {

    static class Heap{
        ArrayList<Integer> ans=new ArrayList<>();

        public void add(int data)
        {
            ans.add(data);

            int x=ans.size()-1; //child
            int par=(x-1)/2;

            while(ans.get(x)<ans.get(par))
            {
                int temp=ans.get(x);
                ans.set(x,ans.get(par));
                ans.set(par,temp);

                x=par;
                par=(x-1)/2;
            }
        }

         public int peek()
        {
            return ans.get(0);
        }

        private void heapify(int i)
        {
            int left=2*i+1;
            int right=2*i+2;
            int minIdx=i;

            if(left<ans.size() &&  ans.get(minIdx)>ans.get(left))
            {
                minIdx=left;
            }

            if(right<ans.size() && ans.get(minIdx)>ans.get(right))
            {
                minIdx=right;
            }

            if(minIdx!=i)
            {
                int temp=ans.get(i);
                ans.set(0,ans.get(minIdx));
                ans.set(minIdx,temp);

                heapify(minIdx);
            }
        }

        public  int remove()
        {
            int data=ans.get(0);

            int temp=ans.get(0);
            ans.set(0,ans.get(ans.size()-1));
            ans.set(ans.size()-1, temp);

            ans.remove(ans.size()-1);

            heapify(0);
            return data;
        }
        public boolean isEmpty()
        {
            return ans.size()==0; 
        }
    }

    public static void main(String[] args) {
        Heap pq=new Heap();

        pq.add(9);
        pq.add(8);
        pq.add(7);
        pq.add(2);
        pq.add(5); // O(nlogn)

        while(!pq.isEmpty())
        {
            System.out.println(pq.peek());
            pq.remove();
        }
    }
}
