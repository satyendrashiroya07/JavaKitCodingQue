import java.io.*;
import java.util.*;
public class  UniqueStringDebug {
    public static int check(String s) {

        HashMap<Integer, Integer> M = new HashMap<Integer, Integer>();


        Set<Character> st = new HashSet<>();
        int n = s.length();
        int f = 0;

        for (int i = 0; i < n; i++) {
            System.out.println("in for loop f: " + f);
            if (st.contains(s.charAt(i))) {
                f = -1;
                System.out.println("in for loop f: " + f);
                break;
            }
            st.add(s.charAt(i));
        }

        System.out.println(f);
        if (f == 0) {
            return 1;
        } else {
            return 0;
        }


    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int t = 1;
        while (t-- > 0) {
            String s = new String();
            s = sc.next();
            int flag = check(s);
            if (flag == 1) {
                System.out.print("Yes");
            } else System.out.print("No");
        }
        return;
    }

}