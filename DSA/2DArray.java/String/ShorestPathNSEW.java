import java.util.*;

class ShorestPathNSEW{

    public static float Calculate(String Direction){
        int x=0;
        int y=0;

        for(int i=0; i<Direction.length(); i++){
            char dir=Direction.charAt(i);
 
            if(dir=='S'){
                     y--;
            }
            else if(dir=='N'){
                y++;
            }
            else if(dir=='W'){
                x--;
            } 
            else if(dir=='E'){ 
                x++;
            }
           
        }

        int x2=x*x;
        int y2=y*y;
        return (float)Math.sqrt(x2+y2);


    }
      public static void main(String[] args) {
          Scanner sc=new Scanner(System.in);
          System.out.print("Enter Direction");
          String Direction=sc.nextLine();
          
          float result= Calculate(Direction);
          System.out.print(result);


      }
}