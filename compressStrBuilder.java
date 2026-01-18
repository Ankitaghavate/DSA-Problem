// class compressStrBuilder
// {
//     public static String toCompressString(String str)
//     {
//         StringBuilder newstr=new StringBuilder("");
//         Integer count=1;

//         for(int i=0;i<str.length();i++)
//         {
//             while(i<str.length()-1 && str.charAt(i)==str.charAt(i+1))
//             {
//                 count++;
//                 i++;
//             }
//             newstr.append(str.charAt(i));

//             if(count>1)
//             {
//                 newstr.append(count.toString());
//             }
//         }
//         return newstr;
//     }
//     public static void main(String[] args) {
//         String str="aabbcccd";

//         String result=toCompressString(str);
//         System.out.println(result);
//     }
// }

