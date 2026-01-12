package solve;
import java.util.*;

public class linklist {

    static LinkedList<Integer> relode(LinkedList<Integer> l1){
        LinkedList<Integer> l2 = new LinkedList<>();
        for (int i=0; i<l1.size();i++){
            if(i % 2 == 0){
                l2.add(l1.get(i));
            }
        }
        for (int i =0; i<l1.size();i++){
            if (i % 2 != 0){
                l2.add(l1.get(i));
            }
        }
        return l2;
    }

    public static void main(String[] args){
        LinkedList<Integer> l1 = new LinkedList<>();
        LinkedList<Integer> l2 = new LinkedList<>();
        l1.add(1);
        l1.add(2);  
        l1.add(3);
        l1.add(4);
        l1.add(5);
        l1.add(6);
        l1.add(7);

        System.out.println("Initial of l1: " + l1);
        l2 = relode(l1);
        System.out.println("l2 Contains: " + l2);
    }
}
