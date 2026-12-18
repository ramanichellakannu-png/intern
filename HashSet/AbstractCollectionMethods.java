
package HashSet;

import java.util.*;

public class AbstractCollectionMethods {

    public static void main(String[] args) {

        Collection<Integer> a = new HashSet<>();

        // Adding elements
        a.add(10);
        a.add(20);
        a.add(30);

        // 1. toString()
        System.out.println("Collection: " + a);

        // 2. size()
        System.out.println("Size: " + a.size());

        // 3. isEmpty()
        System.out.println("Is Empty: " + a.isEmpty());

        // 4. contains()
        System.out.println("Contains 20: " + a.contains(20));

        // 5. iterator()
        Iterator<Integer> it = a.iterator();

        System.out.print("Iterator: ");

        while (it.hasNext()) {
            System.out.print(it.next() + " ");
        }
        System.out.println();

        // 6. toArray()
        java.lang.Object[] arr = a.toArray();

        System.out.println("Array: " + Arrays.toString(arr));

        // 7. addAll()
        Collection<Integer> b = new HashSet<>();

        b.add(40);
        b.add(50);

        a.addAll(b);

        System.out.println("After addAll: " + a);

        // 8. containsAll()
        System.out.println("Contains All: " + a.containsAll(b));

        // 9. remove()
        a.remove(10);

        System.out.println("After remove: " + a);

        // 10. removeAll()
        a.removeAll(b);

        System.out.println("After removeAll: " + a);

        // 11. retainAll()
        Collection<Integer> c = new HashSet<>(
                Arrays.asList(20, 30, 60));

        a.retainAll(c);

        System.out.println("After retainAll: " + a);

        // 12. clear()
        a.clear();

        System.out.println("After clear: " + a);

        // 13. isEmpty()
        System.out.println("Is Empty: " + a.isEmpty());
    }
}
