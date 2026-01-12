package sort;

public class insertionsort {
    public static void main(String[] args){
        int[] arr = {2,3,4,5,6,7,8};

        
        for(int i=1;i<=arr.length-1;i++){
            int current = arr[i];
            int j = i-1;
            while(j>=0 && arr[j]>current){
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = current;
        }
        for(int num : arr){
            System.out.print(num + " ");
        }
    }
}
