package day1;

class string {
    public static void main(String[] args) {

        String str = "programming";

        System.out.println(str.length());
        System.out.println(str.charAt(0));
        System.out.println(str.toUpperCase());
        System.out.println(str.toLowerCase());
        System.out.println(str.substring(0, 4));
        System.out.println(str.equals("programming"));
        System.out.println(str.equalsIgnoreCase("PROGRAMMING"));
        System.out.println(str.concat(" Java"));
        System.out.println(str.contains("gram"));
        System.out.println(str.indexOf("g"));
        System.out.println(str.lastIndexOf("g"));
        System.out.println(str.replace("m", "M"));
        System.out.println(" Java ".trim());
        System.out.println(str.startsWith("pro"));
        System.out.println(str.endsWith("ing"));
    }
}
