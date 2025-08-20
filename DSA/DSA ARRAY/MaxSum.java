
public class MaxSum {
    public static int MaxArraySum(int[] numbers) {
        int Currsum;
        int MaxSum = Integer.MIN_VALUE;

        for (int i = 0; i < numbers.length; i++) {
            int start = i;

            for (int j = i; j < numbers.length; j++) {
                int end = j;
                Currsum = 0; // reset sum for each subarray

                for (int k = start; k <= end; k++) {
                    Currsum += numbers[k];
                }

                if (MaxSum < Currsum) {
                    MaxSum = Currsum;
                }
            }
        }
        System.out.println("Max Sum is " + MaxSum);
        return MaxSum;
    }

    public static void main(String[] args) {
        int numbers[] = {2, 3, 4, 5, 6};
        MaxArraySum(numbers);
    }
}
