
import java.util.Arrays;
import java.util.Scanner;


public class angramString {

    public static boolean Calculate(String Input1, String Input2){
       // boolean result =false;

        char[] ch1=Input1.toCharArray();
        char[] ch2= Input2.toCharArray();

        Arrays.sort(ch1);
        Arrays.sort(ch2);

        return Arrays.equals(ch1,ch2);

    

    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter the String1 --");
        String Input1=sc.nextLine();

        System.out.print("Enter the String2 --");
        String Input2=sc.nextLine();
    System.out.println(Calculate(Input1, Input2));  //
    

    }
    
}
