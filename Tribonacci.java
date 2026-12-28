import java.util.*;

class Tribonacci {
    // Implement Your Solution here
    int tribonacci(int n) {
        int n1 = 0;
        int n2 = 1;
        int n3 = 1;
        int sum = 0;
        if(n<=1){
            return n;
        }
        if(n==2){
            return n-1;
        }
        for(int i = 3; i<=n;i++){
            int temp = n3;
            n3 = n1 + n2 + n3;
            n1= n2;
            n2 = temp;
            //System.out.println("Sum: " +sum+" n1 "+ n1+" n2 "+n2);
        }
        return n3;
    }

    //0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55
    //0, 1, 1, 2, 4, 7, 13, 24, 44, 81, 149, 274, 504, 927, 1705, 3136
    public static void main(String[] args) {

        Tribonacci tri = new Tribonacci();
        int result = tri.tribonacci(15);
        System.out.println(result);
    }
}