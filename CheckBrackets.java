import java.io.*;
import java.util.*;

public class CheckBrackets {
    // Implement your solution here
    //(){}[]
    //([])
    //([)]
    //()
    public String isValid(String s) {
        Stack<Character> stack = new Stack<>();

        for(int i =0; i<s.length();i++){
            char c = s.charAt(i);
            char ch = ' ';
            if(!stack.isEmpty()){
                ch = stack.peek();
            }
            if(c=='('||c=='{'|| c=='[') {
                stack.push(c);
            }
            else if(ch == '(' && c == ')' || ch == '{' && c == '}' || ch == '[' && c == ']'){
                stack.pop();
            }
            else
            {
                return "false";
            }
        }
        if(stack.isEmpty()){
            return "true";
        }
        return "false";

    }

    public static void main(String[] args) throws IOException {
        String result = new CheckBrackets().isValid("(()))");
        System.out.print(String.valueOf(result));
    }
}
