package day1;
class TwosComplement {
    public static void main(String[] args) {
        int n = 5;

        int onesComplement = ~n;
        int twosComplement = onesComplement + 1;

        System.out.println("1's Complement = " + onesComplement);
        System.out.println("2's Complement = " + twosComplement);
    }
}