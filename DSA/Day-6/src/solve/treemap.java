package solve;
import java.util.*;

public class treemap {

    static TreeMap<Character, Integer> getFrquencyCount(String str){
        TreeMap<Character, Integer> tm = new TreeMap<>();
        for(int i=0; i<str.length(); i++){
            char ch = str.charAt(i);
            if(ch == ','){
                continue;

            }
            if(!tm.containsKey(ch)){
                    tm.put(ch,1);
                }
                else{
                    int count = tm.get(ch);
                    count++;
                    tm.put(ch, count);
                }
            
        }
        return tm;
    }  


    public static void main(String[] args){
        String s = "H,e,l,l,o,w";
        TreeMap<Character, Integer> tt = getFrquencyCount(s);
        System.out.println(tt);
    }
}
