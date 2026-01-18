package HashMap;

import java.util.*;

public class hashMap {

    // UNorder data structure


    public static int lar_subarr_0sum(int arr[])
    {
        HashMap<Integer,Integer> hm=new HashMap<>();

        int sum=0;
        int len=0;

        for(int i=0;i<arr.length;i++)
        {
            sum +=arr[i];

            if(hm.containsKey(sum))
            {
                len=Math.max(len,i-hm.get(sum));
            }
            else{
                hm.put(sum,i);
            }
        }

        return len;
    }

    public static int sub_sum_k(int arr[],int k)
    {
        HashMap<Integer,Integer> hm=new HashMap<>();

        int sum=0;
        int count=0;
        hm.put(0,1);


        for(int i=0;i<arr.length;i++)
        {
            sum +=arr[i];

            if(hm.containsKey(sum-k))
            {
                count +=hm.get(sum-k);
            }
            else
            {
                hm.put(sum,hm.getOrDefault(sum,0) +1);
            }
        }
        return count;
    }

    public static void main(String[] args) {
        HashMap<String,Integer> hm=new HashMap<>();

        hm.put("India",1);
        hm.put("America",2);

        System.out.println(hm);
        int code=hm.get("India");
        System.out.println("code "+code);

        System.out.println(hm.get("India"));

        System.out.println(hm.containsKey("India"));
        System.out.println(hm.containsKey("Chaina"));

        System.out.println(hm.remove("America"));
        System.out.println(hm);

        System.out.println(hm.size());

        System.out.println(hm.isEmpty());

        // hm.clear();
        System.out.println(hm);

        Set<String> key=hm.keySet();
        System.out.println(key);

        for(String k : key)
        {
            System.out.println("Keys "+k+"  Codde "+hm.get(k));
        }
 
        LinkedHashMap<String,Integer> lhm=new LinkedHashMap<>();

        lhm.put("India",1);
        lhm.put("Chaina",120);
        lhm.put("USA",3);

        System.out.println(lhm);


         LinkedHashMap<String,Integer> h=new LinkedHashMap<>();

        h.put("India",1);
        h.put("Chaina",120);
        h.put("USA",3);

        System.out.println(h);

        TreeMap<String,Integer> tm=new TreeMap<>();

        tm.put("Dennic Rithe",1);
        tm.put("James Ghosling",2);
        tm.put("Gudio van Rasam",4);

        System.out.println(tm);

        String s1="ank", s2="kan";

        // System.out.println(valid_Anagram(s1,s2));

        int arr[]={15, -2, 2, -8, 1, 7, 10, 23};
        System.out.println(" MAx subarray length "+lar_subarr_0sum(arr));

        hm.clear();
        
        int arr1[]={10,2,-2,-20,10};
        System.out.println(sub_sum_k(arr1,-10));
        
    }
}
