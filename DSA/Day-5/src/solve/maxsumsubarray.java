package solve;

public class maxsumsubarray {

    public static int maxSubArray(int nos[], int k){
        int sum =0;
        for (int i=0; i< k; i++){
            sum = sum + nos[i];
        }
        int maxSum = sum;
        for(int i=k;i<nos.length;i++){
            sum = sum+ nos[i] - nos[i-k];
            if (sum > maxSum){
                maxSum = sum;
            }
        }
        return maxSum;
    }



    public static void main(String[] args){
        int nos[] = {9,8,7,6,8,7,9,88};
        int k=3;
        System.out.println("Maximum Subarray Sum is: " + maxSubArray(nos, k));
    }
}
