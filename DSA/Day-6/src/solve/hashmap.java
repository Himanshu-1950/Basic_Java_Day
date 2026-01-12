package solve;
import java.util.*;


public class hashmap {
    static int[] checkSumTarget(int nos, int target){
        HashMap<Integer,Integer> hm = new HashMap<>();
        for (int i=0; i<nos.length; i++){
            int comp = target - nos[i];
            if(hm.containsKey(comp)){
                
            }
        }
    }

    public static void main(String[] args){
        int nost[]= {6,0,12,4,5,8};
        int target = 4;
        int result[] = checkSumTarget(nos,target);
        System.out.println("This is the: " +result[0]+ "," +result[1]+ );
        System.out.println("{"+result[0] + "," + result[1]+ "}");

    }
}
