package HashMap;
import java.util.*;

public class HashSet1 {

    public static String getStart(HashMap<String,String> tickets)
    {
            HashMap<String,String> reMap=new HashMap<>();

            for(String key : tickets.keySet())
            {
                reMap.put(tickets.get(key),key);
            }

            for(String key : tickets.keySet())
            {
                if(!reMap.containsKey(key))
                {
                    return key;
                }
            }

            return null;
    }
   
    public static void main(String[] args)
     {
        HashSet<Integer> hs=new HashSet<>();
        
        hs.add(1);
        hs.add(2);
        hs.add(3);
        hs.add(4);
        hs.add(5);

        System.out.println(hs);

        // hs.clear();
        System.out.println(hs.size());
        System.out.println(hs.isEmpty());

        if(hs.contains(2))
        {
            System.out.println("Set contains");
        }
        if(hs.contains(9)){
            System.out.println("not present");
        }

        Iterator it=hs.iterator();

        while (it.hasNext()) {
            System.out.println(it.next());
        }

        int[] num={4,5,1,2,2,3,4};

        HashSet<Integer> hs1=new HashSet<>();

        for(int i=0;i<num.length;i++)
        {
            hs1.add(num[i]);
        }

        System.out.println("size "+hs1.size());

        int[] arr1={7,3,9};
        int[] arr2={6,3,9,2,9,4};

        HashSet<Integer> hs3=new HashSet<>();

        //union
        for(int i=0;i<arr1.length;i++)
        {
            hs3.add(arr1[i]);
        }

        for(int i=0;i<arr2.length;i++)
        {
            hs3.add(arr2[i]);
        }

        System.out.println("Union "+hs3.size());

        //INtersection 
        hs3.clear();

        for(int i=0;i<arr1.length;i++)
        {
            hs3.add(arr1[i]);
        }
        int c=0;

        for(int j=0;j<arr2.length;j++)
        {
            if(hs3.contains(arr2[j]))
            {
                c++;
                hs3.remove(arr2[j]);
            }
        }
        System.out.println("Intesection "+c);


        HashMap<String,String> map=new HashMap<>();
        
        map.put("Chennai","Bengaluru");
        map.put("Mumbai","Delhi");
        map.put("Goa","Chennai");
        map.put("Delhi","Goa");

        String start=getStart(map);

        System.out.print(start);

        for(String key : map.keySet())
        {
            System.out.print("-> "+map.get(start));
            start=map.get(start);
        }
        System.out.println();


    }
}
