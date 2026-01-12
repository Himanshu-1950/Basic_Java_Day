package solve;


public class revesarray {

    static int[] revese(int arr[]){
        int start=0;
        int end = arr.length-1;

        while(start<end){
            //swap
            int temp = arr[start];
            arr[start]= arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
        return arr;
    }



    public static void main(String[] args){
        int arr[] = {5,4,3,2,1};

        System.out.print("Initial Array ");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println(" ");
        arr = revese(arr);
        System.out.print("Reversed Array ");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        } 
    }
}
