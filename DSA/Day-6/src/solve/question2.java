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


public class question2 {

    static Node checkNodeIntersection(Node he1, Node he2){
        Node p1, p2;
        p1 = he1;
        p2 = he2;

        while (p1 != p2){
            if( p1 == null){
                p1 = he2;
            }
            else{
                p1 = p1.next;
            }

            if( p2 == null){
                p2 = he1;
            }
            else{
                p2 = p2.next;
            }
        }
        return p1;
    }

    public static void main(String[] args){
        Node he1 = new Node(10);
        he1.next = new Node(20);
        he1.next.next= new Node (30);
        he1.next.next.next= new Node (40);
        he1.next.next.next.next= new Node (50);

        Node he2 = new Node(5);
        he2.next = new Node(15);
        he2.next.next= he1.next.next.next.next;

        Node Intersect = checkNodeIntersection(he1, he2);

        if (Intersect == null){
            System.out.println("The 2 LLs do not intersect");
        }
        else{
            System.out.println("The 2 LLs intersect at a node with valuce " + Intersect.data);
        }
    }

    

}
