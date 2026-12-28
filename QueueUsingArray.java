public class QueueUsingArray {

    private int[] arr;
    private int front;
    private int rear;

    public QueueUsingArray(int cap)
    {
        arr = new int[cap];
        front = 0;
        rear = -1;
    }

    public void offer(int val){
        if(rear == arr.length-1){
            System.out.println("Dont have any space");
        }

        arr[++rear] = val;
    }

    public int poll(){
        if(front == arr.length-1){
            System.out.println("Stack UnderFlow");
        }
        int popp = arr[front];
        arr[front] = 0;
        front++;
        return popp;
    }

    public int peek(){
        if(front == arr.length-1){
            System.out.println("Stack is null");
        }
        return arr[front];
    }

    public boolean isEmpty(){
        if(front == arr.length-1){
            return true;
        }
        return false;
    }

    public static void main(String[] args)
    {
        QueueUsingArray st = new QueueUsingArray(6);

        st.offer(3);
        st.offer(4);
        st.offer(5);
        st.offer(6);
        st.offer(7);
        st.offer(8);
        System.out.println(st.poll());
        System.out.println(st.poll());
        System.out.println("Peek " + st.peek());
        System.out.println(st.isEmpty());

        for(int i : st.arr){
            System.out.println(i);
        }
    }
}
