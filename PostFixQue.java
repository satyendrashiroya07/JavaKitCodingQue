import java.util.*;

public class PostFixQue {
    // NOTE: Please do not modify this function
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String exp = sc.nextLine();

        int val = postfixExpression(exp);
        System.out.println(val);
    }

    // TODO: Implement this method
    static int postfixExpression(String exp) {

        Stack<Integer> stak = new Stack<>();
        List<String> l = List.of("+","-","*","/");
        String[] str = exp.split(" ");
        for(String st: str){
            int r = 0;
            if(!l.contains(st)){
                stak.push(Integer.parseInt(st));
            }
            else{
                int o1 = stak.pop();
                int o2 = stak.pop();
                if(st.equals("/")){
                    r = o2/o1;
                }
                if(st.equals("+")){
                    r = o1+o2;
                }
                if(st.equals("-")){
                    r = o2 - o1;
                }
                if(st.equals("*")){
                    r = o1*o2;
                }
                stak.push(r);
            }
        }
        return stak.peek();
    }
}