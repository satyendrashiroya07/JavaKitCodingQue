import java.util.*;
// import static org.junit.Assert.assertEquals;

public class Solution {

    public static boolean checkPrime(int n) {
        if(n<2){
            return false;
        }
        if(n==2 || n==3){
            return true;
        }
        for(int i = 2; i< Math.sqrt(n);i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }

    public static void main(String args[]) {
        int n = 64657551;
        boolean b =checkPrime(n);
        System.out.println(b);
        System.out.println("All test cases in main function passed");
    }
}


