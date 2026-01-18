public class findShortestPath {

    /**
     * @param str
     * @return
     */
    public static float findShortestPathfun(String str)
    {
        int x=0,y=0;

        for(int i=0;i<str.length();i++)
        {
            char dir=str.charAt(i);

            if(dir=='S')
            {
              y--;
            }
            else if(dir=='N')
            {
                y++;
            }
            else if(dir=='E')
            {
              x++;
            }
            else
            {
              x--;
            }
        }
          int x2=x*x;
            int y2=y*y;

            return (float) Math.sqrt(x2+y2);
      
    }
    public static void main(String[] args) {
       // String str="WNEENESENNN";
        String str="NS";


      float no=  findShortestPathfun(str);
      System.out.println(no);

      String s1="Ank";
      String s2="Ank";
      String s3=new String("Ank");

    //   if(s1==s2)
    //   {
    //     System.out.println("String are equals");
    //   }
    //   if(s1==s3){
    //     System.out.println("String are not equals");
    //   }

      if(s1.equals(s3))
      {
        System.out.println("Strings are equals");
      }
      else{
        System.out.println("String are not equals");
      }
    }
}