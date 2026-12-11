
package day2;

class alternative{
    public static void main(String[] args) {
        int n = 5;

        int x = n ^ (n >> 1);

        System.out.println(n > 0 && (x & (x + 1)) == 0);
    }
}
