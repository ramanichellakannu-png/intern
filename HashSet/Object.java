package HashSet;


import java.util.HashSet;

public class Object {

    public static void main(String[] args) throws InterruptedException {

        HashSet<Integer> numbers = new HashSet<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

        // 1. toString()
        System.out.println("HashSet: " + numbers);

        // 2. hashCode()
        System.out.println("HashCode: " + numbers.hashCode());

        // 3. getClass()
        System.out.println("Class: " + numbers.getClass());

        // 4. equals()
        HashSet<Integer> another = new HashSet<>();
        another.add(10);
        another.add(20);
        another.add(30);

        System.out.println("Equals: " + numbers.equals(another));

        // 5. wait() and notify()
        Thread t1 = new Thread(() -> {
            synchronized (numbers) {
                try {
                    System.out.println("Thread waiting...");
                    numbers.wait();
                    System.out.println("Thread resumed!");
                } catch (InterruptedException e) {
                    System.out.println(e);
                }
            }
        });

        t1.start();

        Thread.sleep(1000);

        synchronized (numbers) {
            System.out.println("Main thread notifying...");
            numbers.notify();
        }

        t1.join();

        // 6. wait(long timeout)
        synchronized (numbers) {
            System.out.println("Waiting for 2 seconds...");
            numbers.wait(2000);
            System.out.println("Timeout completed!");
        }

        // 7. wait(long timeout, int nanos)
        synchronized (numbers) {
            System.out.println("Waiting with nanoseconds...");
            numbers.wait(2000, 500000);
            System.out.println("Nanosecond wait completed!");
        }
    }
}

