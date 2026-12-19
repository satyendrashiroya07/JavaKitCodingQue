public class Stackk {

    private int[] arr;
    private int top;

    public Stackk(int cap)
    {
        arr = new int[cap];
        top = -1;
    }

    public void push(int val){
        if(top == arr.length-1){
            throw new RuntimeException("Stack Overflow");
        }

        arr[++top] = val;
    }

    public int pop(){
        if(top== -1){
            throw new RuntimeException("Stack UnderFlow");
        }
        int popp = arr[top];
        arr[top] = 0;
        top--;
        return popp;
    }

    public int peek(){
        if(top== -1){
            throw new RuntimeException("Stack is empty");
        }
        return arr[top];
    }

    public boolean isEmpty(){
        if(top == -1){
            return true;
        }
        return false;
    }

    public static void main(String[] args)
    {
        Stackk st = new Stackk(6);

        st.push(3);
        st.push(4);
        st.push(5);
        st.push(6);
        st.push(7);
        st.push(8);
        System.out.println(st.pop());
        System.out.println(st.pop());
        System.out.println("top " +st.top);
        System.out.println("Peek " + st.peek());
        System.out.println(st.isEmpty());

        for(int i : st.arr){
            System.out.println(i);
        }
    }
}
