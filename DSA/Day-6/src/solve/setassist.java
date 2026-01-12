package solve;
import java.util.*;


public class setassist {

    static int[] removeDublicat(int nod[]){
        LinkedList<Integer> lhs= new LinkedList<>();
        for (int no : nod){
            lhs.add(no);
        }

        int temp[] = new int [lhs.size()];

        int i = 0;
        for (int no : lhs)
            temp[i++] = no ;
        
        return temp;
    }
    public static void main(String[] args){
        int nod[] = {10,20,30,40,40,40,70,80,90};
        System.out.println("Intially The Array is: ");
        for(int i=0 ; i<=nod.length-1; i++){
            System.out.print(nod[i] + " ");
        }
        nod = removeDublicat(nod);

        System.out.println(" ");
        System.out.println("After Removing Dublicat: ");
        for(int i=0 ; i<=nod.length-1; i++){
            System.out.print(nod[i] + " ");
        }
    }
}
