package solve;
import java.util.*;

class Node {
        int data;
        Node next;
        Node(int no){
            data = no;
            next = null;
        }
    }

public class assist2 {

    static Node cicularway(Node temp){
        HashSet<Node> jj = new HashSet<>();

        while (temp != null){
            if (jj.contains(temp)){
                break;
            }
            jj.add(temp);   
            temp = temp.next;
        }
        return temp;
    }


    public static void main(String[] args){
        Node he1 = new Node(10);
        he1.next = new Node(20);
        he1.next.next= new Node (30);
        he1.next.next.next= new Node (40);
        he1.next.next.next.next= he1.next.next;

        Node nod = cicularway(he1);

        if (nod == null){
            System.out.println("There is No Cycle in the given link list");
        }
        else{
            System.out.println("There is a Cycle in this with the vlaue " + nod.data);
        }
    }
}
