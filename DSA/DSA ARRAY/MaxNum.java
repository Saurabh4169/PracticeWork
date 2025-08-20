
import java.util.Scanner;


public class MaxNum {


    public static int Max(int[] number){
        
        int maxnum=Integer.MIN_VALUE;
        //int minnum=Integer.MAX_VALUE;

        for (int i=0; i<number.length; i++)
        {
            if(maxnum<number[i]){
                maxnum=number[i];
            }
        }
        return  maxnum;
    }

    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        System.out.println("enter size of array");
        int n=sc.nextInt();
        int[] number=new int[n];

        System.out.println("Enmter element");
        for(int i=0; i<number.length; i++)
        {
                 number[i]=sc.nextInt();
        }

        int maximum= Max(number);

        System.out.print("Max number is "+maximum);
       

        

      
        
    }
    
}
