

import java.util.Scanner;


public class RepeatedString {

    public static void CountRepeat(String input){
        StringBuilder sb=new StringBuilder();

        for(int i=0; i<input.length(); i++){
            int count=1;
            char current=input.charAt(i);
            while (i<input.length()-1 && input.charAt(i)==input.charAt(i+1)) { 
                count++;
                i++;
                
            }
            sb.append(current);
            if(count>1){
                sb.append(count);
            }

        }
        System.out.println("compresses string" + sb.toString());
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Input String");
        String input=sc.nextLine();
        CountRepeat(input);
    }

    
}
