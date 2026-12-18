package HashSet.Collection ;

import java.util.*;

public class ParellelStream {
    public static void main(String[] args) {

        Collection<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);

        numbers.parallelStream()
               .forEach(n -> System.out.println(n));
    }
}