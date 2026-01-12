package solve;
import java.util.*;

public class linklist {

    static LinkedList<Integer> rotatell(LinkedList<Integer>l1, int k){
        for (int i=0; i <=k ; i++){
            l1.add(0,l1.get(l1.size()-1));
            l1.removeLast();
        }
        return l1;
    }


    public static void main(String[] args) {
        LinkedList<Integer> l1 = new LinkedList<>();
        for (int i=10; i<=60; i=i+10){
            l1.add(i);
        }
        System.out.println("Initially Linked List: " + l1);

        int k=7;
        k = k % l1.size();
        if(k != 0){
            l1= rotatell(l1, k);
        }
        System.out.println("Atfer rotating the ll, it conatains " + l1);
    }
}
