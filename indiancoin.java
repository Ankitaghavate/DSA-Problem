import java.lang.reflect.Array;
import java.util.*;;
public class indiancoin {
    public static void main(String[] args) {
         int[] coin={1,2,5,10,20,50,100,500,2000};
        // Integer coin[]={1,2,5,10,20,50,100,500,2000};


        // Arrays.sort(coin,Comparator.reverseOrder());
        Arrays.sort(coin);

        int count=0;
        int amount=17;

        for(int i=coin.length-1;i>=0;i--)
        {
            if(amount>=coin[i])
            {
                while (amount>=coin[i]) {
                    count++;
                    amount=amount-coin[i];
                }
            }
        }
        System.out.println(count);
    }
}
