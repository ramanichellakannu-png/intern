package day7;

import java.util.LinkedList;

public class list{

    public static void main(String[] args) {

        LinkedList<Integer> list = new LinkedList<>();

        // Insert elements
        list.add(10);
        list.add(20);
        list.add(30);

        System.out.println("Linked List: " + list);

        // Insert at beginning
        list.addFirst(5);

        // Insert at end
        list.addLast(40);

        System.out.println("After Insertion: " + list);

        // Remove element
        list.remove(2);

        System.out.println("After Deletion: " + list);

        // Search element
        System.out.println("Contains 20: " + list.contains(20));

        // Display elements
        System.out.println("Traversal:");

        for (int value : list) {
            System.out.print(value + " ");
        }
    }
}
