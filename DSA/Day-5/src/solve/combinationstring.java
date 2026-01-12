package solve;

public class combinationstring {

    static void printSS(String s, int index, String ss){
        // base case
        if(index == s.length()){
            System.out.println(ss);
            return;
        }

        // exclude
        printSS(s, index+1, ss);

        // include
        printSS(s, index+1, ss + s.charAt(index));
    }


    public static void main(String[] args){
        String s = "abc";

        System.out.println("All possible subsequences are: ");
        printSS(s,0,"");// s-given string, 0-current index, ss- current combination string
    }
}
