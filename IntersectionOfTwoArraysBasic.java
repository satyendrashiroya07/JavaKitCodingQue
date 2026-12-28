import java.io.*;
import java.util.*;


class IntersectionOfTwoArraysBasic{
    public static void main(String args[]) throws IOException{

        //19
        //34 5 1 -83 11 38 -21 -20 -10 67 -53 80 64 71 -26 -2 -89 65 -53
        //17
        //-10 -21 -26 34 80 11 -2 -53 -53 1 67 71 -20 5 38 64 -83
        //out -83 -53 -53 -26 -21 -20 -10 -2 1 5 11 34 38 64 67 71 80
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Integer> a = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            a.add(sc.nextInt());
        }
        int m = sc.nextInt();
        List<Integer> b = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            b.add(sc.nextInt());
        }
        List<Integer> result = intersectionOfTwoArrays(n,a,m,b);
        BufferedWriter output = new BufferedWriter(new OutputStreamWriter(System.out));
        for (Integer x : result) {
            output.write(x+" ");
        }
        output.flush();
    }

    static List<Integer> intersectionOfTwoArrays(int n, List<Integer>a, int m, List<Integer>b){

        List<Integer> list = new ArrayList<>();
        Map<Integer,Integer> m1 = new HashMap<>();
        for(int i: a){
            m1.put(i, m1.getOrDefault(i,0)+1);
        }

        for(int i: b){
            if(m1.containsKey(i)){
                list.add(i);
                m1.put(i,m1.getOrDefault(i,0)-1);
            }
        }
        return list.stream().sorted((e1,e2)->Integer.compare(e1,e2)).toList();
    }
}