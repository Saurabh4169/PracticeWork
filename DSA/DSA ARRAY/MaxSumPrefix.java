


public class MaxSumPrefix{
    
    public static void  calculate(int numbers[]){

        int currSum=0;
        int maxsum=Integer.MIN_VALUE;

        int prefix[]= new int[numbers.length];
        prefix[0]=numbers[0];

        for(int i=1; i<prefix.length; i++)
        {
              prefix[i]=prefix[i-1]+numbers[i];
        }

        for(int i=0; i<numbers.length; i++){
            int start=i;
            {
                for(int j=i; j<numbers.length; j++){
                    int end=j;

                   currSum =  start ==0 ? prefix[end]: prefix[end]-prefix[start-1];

                   if(maxsum<currSum){
                        maxsum=currSum; 
                   }

                }
            }
        }

        System.out.println("max sum="+maxsum);



        

    }

    public static void Kadanes(int numbers[]){
        int currSum=0;
        int MaxSum=0;

        for(int i=0; i<numbers.length; i++)
        {
            currSum=currSum+numbers[i];

            if(currSum<0){
                currSum=0;
            }

                MaxSum=Math.max(currSum, MaxSum);
        }

        System.out.print("Kadan Max Sum is "+MaxSum);

    }
    public static void main(String[] args) {
        int numbers[] ={1,2,3};
        calculate(numbers);
        Kadanes(numbers);
    }
}