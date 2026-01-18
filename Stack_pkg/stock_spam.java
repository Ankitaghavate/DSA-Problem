package Stack_pkg;

import java.util.Stack;

public class stock_spam {
    public static void stockSpam(int stocks[],int spam[])
    {
        Stack<Integer> s=new Stack<>();
        spam[0]=1;
        s.push(0);

        for(int i=1;i<stocks.length;i++)
        {
            int currPrice=stocks[i];
            while(!s.isEmpty() && currPrice>stocks[s.peek()])
            {
                s.pop();
            }
            if(s.isEmpty())
            {
                spam[i]=i+1;
            }
            else{
                int prevHigh=s.peek();
                spam[i]=i-prevHigh;
            }
            s.push(i);   
        }

    }
    public static void main(String[] args) {
        int[] stock={100,200,300,400,500};
        int[] spam=new int[stock.length];

        stockSpam(stock,spam);

        for(int i=0;i<spam.length;i++)
        {
            System.out.println(spam[i]+" ");
        }


    }
    
}
