import java.util.*;

public class QueueQue
{
    private static Queue<Integer> que = new LinkedList<>();

    public void insert(int element)
    {
        que.offer(element);
    }

    public int getFirst()
    {
        return que.poll();
    }

    public static void main(String[] args)
    {
        QueueQue sol = new QueueQue();
        List<Integer> ll = new ArrayList<>();

        Scanner sc = new Scanner(System.in);
        String exp = sc.nextLine();
        for(int i = 0; i<Integer.parseInt(exp);i++)
        {
            String q = sc.nextLine();
            String[] arr = q.split(" ");
            if(arr.length > 1)
            {
                sol.insert(Integer.parseInt(arr[1]));
            }
            else
            {
                ll.add(sol.getFirst());
            }
        }
        for(int l:ll){
            System.out.println(l);
        }
    }
}