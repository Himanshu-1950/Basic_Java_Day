package solve;

import java.util.*;

public class stack {

    static boolean isExprValid(String expr){
        Stack<Character> s = new Stack<Character>();
        for(int i=0; i< expr.length(); i++){
            char ch1 = expr.charAt(i);
            if(ch1 == '(' || ch1 == '{' || ch1 == '['){
                s.push(ch1);
            }
            else{
                if(s.isEmpty()){
                    return false;
                }
                char ch2 = s.pop();
                if(ch1 == ')'&& ch2 != '(' || ch1 == '}' && ch2 != '{' || ch1 == ']' && ch2 !='['){
                    return false;
                }
            }

        }
        if (!s.isEmpty()){
            return false;
        }
        return true;

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the expression containing parenthersis only: ");
        String expr = sc.next();
        System.out.println("Is the expression valid? " + isExprValid(expr));
    }
}
