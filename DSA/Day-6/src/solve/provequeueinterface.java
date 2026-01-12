package solve;
import java.util.*;

public class provequeueinterface {
    public static void main(String[] args){
        //Queue<Integer> q1 = new Queue<Integer>(); // error queue is an interface
        //Queue<Integer> q2 = new ArrayList<>();  //error
        Queue<Integer> q3 = new LinkedList<>();

        q3.offer(10);
        for (int i=20; i<=60 ; i=i+20){
            q3.offer(i);
        }


        System.out.println("q3 Contains " +q3);
        System.out.println("Deleting 1 by 1 element q3");
        while (!q3.isEmpty()){
            System.out.print(" "+q3.poll());
        }
    }
}
