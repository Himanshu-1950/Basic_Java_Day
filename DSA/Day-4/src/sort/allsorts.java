package sort;

import java.util.*;

public class allsorts {
    static void insertionsort(int arr[], int n){
        for(int i=1;i<n;i++){
            int curr=arr[i];
            int prev=i-1;
            while(prev>=0 && arr[prev]>curr){
                arr[prev+1]=arr[prev];
                prev--;
            }
            arr[prev+1]=curr;
        }
    }

    static void bubblesort(int arr[], int n){
        for(int i=0;i<n;i++){
            for(int j=0;j<n-i-1;j++){
                if(arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
    }

    static void printarray(int arr[], int n){
        for(int i=0;i<n;i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args){
        // int n=5;
        // int arr[] = {12,6,3,6,3};

        System.out.print("Enter the number of elements: ");
        Scanner sc = new Scanner(System.in);
        int n =sc.nextInt();

        System.out.print("Enter the elements: ");
        int arr[]= new int [n];
        for (int i= 0; i< arr.length; i++) {
            arr[i]= sc.nextInt();            
        }

        System.out.print("The Insertion Sort: ");
        insertionsort(arr, n);
        printarray(arr,n);

        System.out.print("The Bubble Sort: ");
        bubblesort(arr, n);
        printarray(arr,n);

    }
}
