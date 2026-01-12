package solve;
import java.util.*;

public class priorityqueue {
    public static void main(String[] args){
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.offer(5);
        pq.offer(4);
        pq.offer(8);
        pq.offer(1);
        pq.offer(3);

        System.out.println("pq Contains " + pq);
        System.out.println("Removing 1 by 1 element from pq");
        while(!pq.isEmpty()){
            System.err.print(pq.poll()+ " ");
        }
    }
}
