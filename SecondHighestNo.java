import java.util.Arrays;

public class SecondHighestNo {
    public static void main(String[] args){

        int[] arr = {23,34,12,21,45,56,67,87,78,9,90};

        int n = Arrays.stream(arr).boxed().sorted((e1,e2)->Integer.compare(e2,e1))
                .skip(1).findFirst().orElse(0);
        System.out.println(n);
    }
}
