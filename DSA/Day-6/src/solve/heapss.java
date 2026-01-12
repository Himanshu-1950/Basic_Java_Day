package solve;
import java.util.*;

//wap to determina the kth largerst element from a given array of integer without sorting the array
//for largerst element , use min heap
public class heapss {
    static int findthelargest(int nos[] , int k){
        PriorityQueue<Integer> pq = new PriorityQueue<Integer>();
        for(int i=0; i<nos.length; i++){
            pq.offer(nos[i]);
            if(pq.size()>k){
                pq.poll();
            }
        }
        return pq.peek();
    }

    public static void main(String[] args){
        int nos[] = {5,4,8,1,3};
        int k= 1;
        for (int i=0;i<nos.length; i++){
            System.out.print(nos[i]+ " ");
        }
        System.out.println();
        System.out.println(k + " largest element from nos[] is " + findthelargest(nos, k));
    }
}
