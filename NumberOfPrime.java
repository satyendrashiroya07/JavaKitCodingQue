import java.io.*;
import java.util.*;

public class NumberOfPrime {
    // Implement your solution by completing the below function
    public int countPrimes(int n) {
        int c = 0;
// 2,3,5,7
        for(int i = 2; i<n;i++){
            int f = 0;
            int m = 2;

            while(m<=Math.sqrt(i)){
                if(i%m ==0){
                    f = -1;
                    break;
                }
                m++;
            }
            if(f==0){
                c++;
            }
        }

        return c;
    }

    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        int num = scanner.nextInt();
        scanner.close();
        int result = new NumberOfPrime().countPrimes(num);
        System.out.print(Integer.toString(result));
    }
}