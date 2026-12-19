import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class HashMapQue {
    public static void main(String[] args){

        Map<String,Integer> map = new HashMap<>();

        map.put("Sattu",1);
        map.put("Satyendra",2);
        map.put("Diksha",3);

        for(Map.Entry<String,Integer> m : map.entrySet()){
            System.out.println(m.getKey()+" "+ m.getValue());
        }

        Iterator<Map.Entry<String, Integer>> iterator = map.entrySet().iterator();
        while(iterator.hasNext()){
            Map.Entry<String, Integer> m = iterator.next();
            System.out.println(m.getKey()+" "+m.getValue());
        }
    }
}
