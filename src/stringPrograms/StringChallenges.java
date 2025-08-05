
public class StringChallenges {

    public static void main(String[] args) {
        challenge1();
        challenge2();
        challenge3();
        challenge4();
        challenge5();
        challenge6();
        challenge7();
    }

    // Challenge 1: Compare String Equality
    static void challenge1() {
        System.out.println("Challenge 1:");
        String a = "Java";
        String b = new String("Java");
        System.out.println(a == b);           // false
        System.out.println(a.equals(b));      // true
        System.out.println();
    }

    // Challenge 2: String Pool Behavior
    static void challenge2() {
        System.out.println("Challenge 2:");
        String s1 = "test";
        String s2 = "te" + "st";
        String s3 = "te";
        String s4 = s3 + "st";
        System.out.println(s1 == s2);         // true
        System.out.println(s1 == s4);         // false
        System.out.println(s1.equals(s4));    // true
        System.out.println();
    }

    // Challenge 3: Reverse Each Word in a Sentence
    static void challenge3() {
        System.out.println("Challenge 3:");
        String input = "Java is fun";
        String[] words = input.split(" ");
        for (String word : words) {
            System.out.print(new StringBuilder(word).reverse().toString() + " ");
        }
        System.out.println("\n");
    }

    // Challenge 4: Count Character Occurrences
    static void challenge4() {
        System.out.println("Challenge 4:");
        String str = "hello world";
        char ch = 'l';
        int count = 0;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == ch) {
                count++;
            }
        }
        System.out.println("Count: " + count);  // 3
        System.out.println();
    }

    // Challenge 5: Palindrome Check
    static void challenge5() {
        System.out.println("Challenge 5:");
        String s = "madam";
        String reversed = new StringBuilder(s).reverse().toString();
        System.out.println(s.equals(reversed)); // true
        System.out.println();
    }

    //challenge 5.a :Pallindrome check without StringBuilders
    static void challenge5a() {
        System.out.println("Challenge 5.a:");
        String s = "madam";
        String reversed = "";
        for (int i = s.length() - 1; i >= 0; i--) {
            reversed += s.charAt(i);
        }
        System.out.println(s.equals(reversed)); // true
        System.out.println();
    }
    // Challenge 6: Remove Duplicate Characters
    static void challenge6() {
        System.out.println("Challenge 6:");
        String str = "programming";
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (result.indexOf(String.valueOf(c)) == -1) {
                result.append(c);
            }
        }
        System.out.println(result); // progamin
        System.out.println();
    }
    // Challenge 6.a: Remove Duplicate Characters without StringBuilders
    static void challenge6a() {
        System.out.println("Challenge 6.a:");
        String str = "programming";
        String result = "";
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (result.indexOf(String.valueOf(c)) == -1) {
                result += c;
            }
        }
        System.out.println(result); // progamin
        System.out.println();
    }

    // Challenge 7: Longest Word in a Sentence
    static void challenge7() {
        System.out.println("Challenge 7:");
        String sentence = "Java is awesome and powerful";
        String[] words = sentence.split(" ");
        String longest = "";
        for (String word : words) {
            if (word.length() > longest.length()) {
                longest = word;
            }
        }
        System.out.println("Longest: " + longest); // awesome
        System.out.println();
    }
}
