package solve;
import java.util.*;

public class consecutivesequence {

    static int methosconsecutive(int nos[]){
        HashSet<Integer> ta = new HashSet<>();
        for (int i= 0 ; i< nos.length; i++){
            ta.add(nos[i]);
        }
        
        for (int i= 0 ; i< nos.length; i++){
            get.(nos[i]);
        }
    }

    public static void main(String[] args){
        int nos[] = {10,4,20,1,3,2};

        int nn = methosconsecutive(nos);
        System.out.println("This is the "+ nn);
    }
}
