package solve;

public class string {

    static int atoi(String s) {
        String s1="";
        int i;
        for(i=0; i<s.length();i++){
            char ch = s.charAt(i);
            if (ch != ' '){
                s1 = s1 + ch;
            }
            boolean possible = true;
            i=0;
            if (s1.charAt(0) == '-'){
                possible = false;
                i=1;
            }
            int no=0;
            for (;i<s1.length();i++){
                ch = s1.charAt(i);
                if (!(ch < '0' || ch > '9')){
                    break;
                }
                no = no*10 + ((int)ch - 48);
            }
            if (!possible){
                no = -no;
            }
        }
        return 0;
    }



    public static void main(String[] args){
        String s="1337c0d3";
        int no= atoi(s);
        System.out.println("S Contains: " + s);
        System.out.print("n Contains: " + no);
    }
}
