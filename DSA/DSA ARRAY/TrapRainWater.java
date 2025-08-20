
public class TrapRainWater {


    public static int Calculate(int height[]){
        int n= height.length;

        //creating array for left max
        int LeftMAx[] =new int [n];
        LeftMAx[0]=height[0];
         // finding left max
        for(int i=1; i<n; i++)
        {
            LeftMAx[i]=Math.max(height[i], LeftMAx[i-1]);
        }

        // creating array for right max
        int RightMAx[]=new int[n];
        RightMAx[n-1]=height[n-1];
        
        for(int i=n-2; i>=0; i--)
        {
           RightMAx[i]=Math.max(height[i], RightMAx[i+1]);
        }

        int trapWater=0;
        for (int i=0; i<n; i++){
         int WaterLevel=Math.min(LeftMAx[i], RightMAx[i]);
               
            trapWater= trapWater+ WaterLevel- height[i];
        }
        //System.out.print(trapWater);
        return trapWater;
        




    }

    public static void main(String[] args) {
        int height[]={4,2,0,6,3,2,5};
       int totalWaterTraped= Calculate(height);

        System.out.println("Water traped is "+totalWaterTraped);
    }


    
}
