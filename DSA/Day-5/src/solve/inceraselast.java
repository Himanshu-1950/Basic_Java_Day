package solve;

// Increase the last element of an array by 1

public class inceraselast {

    static int[] addToarray(int nos[]){
        //read the array from right to left
        for (int i=nos.length-1;i>=0;i--){
            if(nos[i]!=9){
                //case 1
                nos [i]++;
                return nos;
            }
            //case 2
            nos[i]=0;
        }

        //case 3
        int result[]= new int [nos.length+1];
        return result;
    }



    public static void main(String[] args){
        int nos[]= {1,2,3,4,5};

        System.out.println("Initial array:");
        for (int i=0;i<nos.length;i++){
            System.out.print(nos[i]+" ");
        }
        System.out.println(" ");

        nos=addToarray(nos);
        System.out.println("After increasing last element by 1:");
        for(int i=0;i<nos.length;i++){
            System.out.print(nos[i]+" ");
        }

    }
}
