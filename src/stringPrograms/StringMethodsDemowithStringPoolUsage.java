package stringPrograms;

public class StringMethodsDemowithStringPoolUsage {
    public static void main(String[] args) {

        String s1 = "Hello";
        String s2 = "Hello";
        String s3 = "hello";
        String s4 = new String("Hello");

        // Compares content of strings - case-sensitive
        System.out.println("s1.equals(s2): " + s1.equals(s2)); // true - same content, same case
        System.out.println("s1.equals(s3): " + s1.equals(s3)); // false - same content, different case

        // Compares references, not content
        System.out.println("s1 == s4: " + (s1 == s4)); // false - s4 is created with new, different object
        System.out.println("s1 == s2: " + (s1 == s2)); // true - both are interned string literals

        // Compares content ignoring case
        System.out.println("s1.equalsIgnoreCase(s3): " + s1.equalsIgnoreCase(s3)); // true
        System.out.println("s1.equalsIgnoreCase(s4): " + s1.equalsIgnoreCase(s4)); // true

        // Check if string ends with given suffix
        System.out.println("s1.endsWith(\"o\"): " + s1.endsWith("o")); // true

        // Check if string starts with given prefix
        System.out.println("s1.startsWith(\"H\"): " + s1.startsWith("H")); // true

        // Check if string starts with given prefix from offset
        System.out.println("s1.startsWith(\"e\", 1): " + s1.startsWith("e", 1)); // true

        // Lexicographic comparison (case-sensitive)
        System.out.println("s1.compareTo(s2): " + s1.compareTo(s2)); // 0 (equal)
        System.out.println("s1.compareTo(s3): " + s1.compareTo(s3)); // Negative (uppercase < lowercase)
        System.out.println("s3.compareTo(s1): " + s3.compareTo(s1)); // Positive

        // Lexicographic comparison ignoring case
        System.out.println("s1.compareToIgnoreCase(s3): " + s1.compareToIgnoreCase(s3)); // 0 (ignores case)

        // Checks if substring exists
        System.out.println("s1.contains(\"l\"): " + s1.contains("l")); // true
        System.out.println("s1.contains(\"o\"): " + s1.contains("o")); // true
        System.out.println("s1.contains(\"H\"): " + s1.contains("H")); // true
        System.out.println("s1.contains(\"e\"): " + s1.contains("e")); // true
        System.out.println("s1.contains(\"llo\"): " + s1.contains("llo")); // true
        System.out.println("s1.contains(\"ll\"): " + s1.contains("ll")); // true

        // Additional commonly asked methods:

        // Converts string to lowercase
        System.out.println("s1.toLowerCase(): " + s1.toLowerCase()); // hello

        // Converts string to uppercase
        System.out.println("s1.toUpperCase(): " + s1.toUpperCase()); // HELLO

        // Length of the string
        System.out.println("s1.length(): " + s1.length()); // 5

        // Character at index
        System.out.println("s1.charAt(1): " + s1.charAt(1)); // e

        // Index of character or substring
        System.out.println("s1.indexOf('l'): " + s1.indexOf('l')); // 2
        System.out.println("s1.indexOf(\"lo\"): " + s1.indexOf("lo")); // 3

        // Last index of character
        System.out.println("s1.lastIndexOf('l'): " + s1.lastIndexOf('l')); // 3

        // Substring
        System.out.println("s1.substring(1): " + s1.substring(1)); // ello
        System.out.println("s1.substring(1, 4): " + s1.substring(1, 4)); // ell

        // Replace characters
        System.out.println("s1.replace('l', 'x'): " + s1.replace('l', 'x')); // Hexxo

        // Trim leading/trailing whitespace
        String s5 = "   Hello   ";
        System.out.println("s5.trim(): [" + s5.trim() + "]"); // [Hello]

        //split method
        String s6 = "Hello,World,Java";
        String[] words = s6.split(",");
        for (String word : words) {
            System.out.println(word);
        }
        //
    }
}

