import java.util.Arrays;
import java.util.IntSummaryStatistics;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.List;

public class StreamQue {
    public static void main(String[] args){

        List<Integer> ll = List.of(23,12,43,56,67,78,89,21);

        IntSummaryStatistics sm = ll.stream().mapToInt(n->(int)n).summaryStatistics();
        System.out.println("Value of sm: " +sm);

        List<String> lll = List.of("sattu", "diksha");

        List<Integer> ll1 = ll.stream().filter(n->n%2==0).toList();
        System.out.println(ll1);

        Long c = ll.stream().count();
        System.out.println(c);

        Map<Boolean, List<Integer>> map =ll.stream().collect(Collectors.partitioningBy(n->n%2==0));
        System.out.println(map.get(true));
        System.out.println(map.get(false));

        ll.stream().sorted((e1,e2)->Integer.compare(e2,e1)).distinct().findFirst().ifPresent(n->System.out.println(n));

        int sum  = ll.stream().reduce(0,(a,b)->a+b);
        //or method reference
        int sum1  = ll.stream().reduce(0,Integer::sum);
        System.out.println(sum);
        System.out.println(sum1);

        List<String> su = lll.stream().map(String::toUpperCase).collect(Collectors.toList());
        List<String> suu = lll.stream().map(n->n.toUpperCase()).toList();
        System.out.println(su);
        System.out.println(suu);

        //find first name from each name like "Satyendra Chaurasiya" output should Satyendra

        List<String> str = List.of("Satyendra Chaurasiya", "Diksha Chaurasiya", "Anjali Kumari");

        List<String> ss = str.stream().map(n->{
         String[] str1 = n.split(" ");
         return str1[0];

        }).toList();

        System.out.println(ss);

        System.out.println(ll.stream().allMatch(n->n>0));
        System.out.println(ll.stream().noneMatch(n->n<0));


        List<List<Integer>> nestedNumbers = Arrays.asList(Arrays.asList(1, 2),
                Arrays.asList(3, 4, 5));

        List<Integer> nll = nestedNumbers.stream().flatMap(n->n.stream()).toList();
        List<Integer> n1ll = nestedNumbers.stream().flatMap(List::stream).toList();
        System.out.println(n1ll);
        System.out.println(nll);

    }
}
