// import java.util.*;
public class evenorodd {
    public static void evenOrodd(int n)
    {
        int bitmask=1;

        if((n & bitmask) == 0)
        {
            System.out.println("Even");
        }
        else{
            System.out.println("Odd");
        }
    }
    public static void main(String[] args) {
        evenOrodd(10);
        evenOrodd(13);
    }
}
