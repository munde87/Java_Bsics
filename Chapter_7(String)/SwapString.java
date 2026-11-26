// given string swap them without using third variable


class SwapString {
    public static void main(String[] args) {
        String s1 = "hsgroup";
        String s2 = "nagpur";
        System.out.println("String s1: " + s1 + " String s2: " + s2 + " before swap");
        swap(s1, s2);
    }

    private static void swap(String s1, String s2) {
        s1 = s1.concat(s2);
        s2 = s1.substring(0, s1.length() - s2.length());
        s1 = s1.substring(s2.length());
        System.out.println("String s1: " + s1 + " String s2: " + s2 + " after swap");
    }
}


