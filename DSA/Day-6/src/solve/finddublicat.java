package solve;


public class finddublicat {
    public static void main(String[] args){
        int arr[]= {2,3,4,5,3,2,3,2,3,2,3,2,3};
        int j = 0;
        for(int i=0; i<arr.length; i++){
            if(arr[i] != arr[j]){
                j++;
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
            System.out.println(arr[j]);
        }
        
    }
}
