package solve;

import java.util.*;

public class addtopair {


    //------- 1st - Brute Force Approach -------
    // static boolean isSumPair(int nos[], int target){
    //     for (int i=0;i<nos.length-1;i++){
    //         for(int j=i+1;j<nos.length;j++){
    //             if(nos[i]+nos[j]==target){
    //                 System.out.println("Pair found: " + nos[i] + ", " + nos[j]);
    //                 return true;
    //             }
    //         }
    //     }
    //     System.out.println("No such pair found");
    //     return false;
        
    // }


    //------- 2nd - Optimal Approach -------
    // static boolean isSumPair(int nos[],int target){
    //     int i=0;
    //     int j=nos.length-1;
    //     Arrays.sort(nos); // Sort the array first
    //     while(i<j){
    //         if(nos[i]+nos[j]==target){
    //             System.out.println("Pair found: " + nos[i] + ", " + nos[j]);
    //             return true;
    //         }
    //         else if(nos[i]+nos[j]<target){
    //             i++;
    //         }
    //         else{
    //             j--;
    //         }
    //     }
    //     return false;
    // }

    //------- 3rd - Hashing Approach -------
    static boolean isSumPair(int nos[], int target) {
        HashSet<Integer> seen = new HashSet<>();
        for(int i=0; i<nos.length; i++){
            int complement = target - nos[i];
            if(seen.contains(complement)){
                System.out.println("Pair found: " + nos[i] + ", " + complement);
                return true;
            }
            seen.add(nos[i]);
        }
        return false;

    }


    public static void main(String[] args){
        int nos[] = {1,2,3,4,5};
        int target = 9;
        System.out.println("Does sum of any 2 distinct elements equal to target?- " + isSumPair(nos, target));
    }
}
