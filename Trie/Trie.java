package Trail;

public class Trie {
    static class Node
    {
        Node childern[]=new Node[26];
        boolean eow=false;
        int freq;

        Node()
        {
             for(int i=0;i<childern.length;i++)
            {
                childern[i]=null;
            }
            freq=1;
        }
        
    }
    public static Node root=new Node();


    public static void insert(String word)
    {
        Node curr=root;
        for(int i=0;i<word.length();i++)
        {
            int idx=word.charAt(i)-'a';

            if(curr.childern[idx]==null)
            {
                curr.childern[idx]=new Node();
            }
            else
            {
                curr.childern[idx].freq++;
            }
            if(i==word.length()-1)
            {
                curr.childern[idx].eow=true;
            }
            curr=curr.childern[idx];
        }
    }

    
    public static void insert_prefix(String word)
    {
        Node curr=root;
        for(int i=0;i<word.length();i++)
        {
            int idx=word.charAt(i)-'a';

            if(curr.childern[idx]==null)
            {
                curr.childern[idx]=new Node();
            }
            else
            {
                curr.childern[idx].freq++;
            }
            
            curr=curr.childern[idx];
        }

        for(int i=0;i<word.length();i++)
        {
            
        }
    }

    public static boolean search(String word)
    {
        Node curr=root;
        for(int level=0;level<word.length();level++)
        {
            int idx=word.charAt(level)-'a';

            if(curr.childern[idx]==null)
            {
                return false;
            }

            curr=curr.childern[idx];
        }
        return curr.eow==true;
    }

    public static boolean wordbreak(String key)
    {
        if(key.length()==0)
        {
            return true;
        }

        for(int i=1;i<=key.length();i++)
        {
            if(search(key.substring(0,i)) && wordbreak(key.substring(i)))
            {
                return true;
            }
            // return true;
        }
        return false;
    }
    public static void main(String[] args) {

        String[] str=new String[]{"the","a","there","their","any","thee"};

        for(int i=0;i<str.length;i++)
        {
            insert(str[i]);
        }

        System.out.println(search("the"));
        System.out.println(search("thor"));

        String key="thereany";

        System.out.println(wordbreak(key));    
        System.out.println();

    }

}
