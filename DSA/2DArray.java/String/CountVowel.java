
import java.util.Scanner;


public class CountVowel {

    public static int Calculate(String Input){
         int count=0;
        for(int i=0; i<Input.length(); i++){
            
            char ch= Input.charAt(i);
            if(ch=='a'|| ch=='e'|| ch=='i' || ch=='o'|| ch=='u'){
              count++;

            }
        
        
        }
        return count;
        }


    

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Input string");
        String Input=sc.nextLine();
       int result= Calculate(Input);
       System.out.print(result);
    }


    
}
