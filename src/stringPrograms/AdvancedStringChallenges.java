
import java.util.*;

public class AdvancedStringChallenges {

    public static void main(String[] args) {
        System.out.println("1. Are Anagrams: " + areAnagrams("listen", "silent"));
        System.out.println("2. First Non-Repeating Character: " + firstNonRepeatingChar("swiss"));
        System.out.println("3. Remove Duplicates: " + removeDuplicates("programming"));
        System.out.println("4. Is Rotation: " + isRotation("abcd", "cdab"));
        System.out.println("5. Compressed String: " + compressString("aaabbc"));
        System.out.println("6. Duplicate Characters:");
        printDuplicateCharacters("JavaJungle");
        System.out.println("7. Only Digits: " + containsOnlyDigits("12345"));
        System.out.println("8. Longest Palindromic Substring: " + longestPalindrome("forgeeksskeegfor"));
        System.out.println("9. Valid Palindrome: " + isValidPalindrome("A man, a plan, a canal: Panama"));
        System.out.println("10. All Unique Characters: " + allUniqueCharacters("abcdef"));
    }

    // 1. Anagram check
    static boolean areAnagrams(String s1, String s2) {
        char[] a = s1.toCharArray();
        char[] b = s2.toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        return Arrays.equals(a, b);
    }

    // 2. First non-repeating character
    static Character firstNonRepeatingChar(String s) {
        LinkedHashMap<Character, Integer> map = new LinkedHashMap<>();
        for (char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getValue() == 1) return entry.getKey();
        }
        return null;
    }

    // 3. Remove duplicates but keep first occurrence
    static String removeDuplicates(String s) {
        StringBuilder sb = new StringBuilder();
        Set<Character> seen = new HashSet<>();
        for (char c : s.toCharArray()) {
            if (!seen.contains(c)) {
                seen.add(c);
                sb.append(c);
            }
        }
        return sb.toString();
    }

    // 4. Check if one string is rotation of another
    static boolean isRotation(String s1, String s2) {
        return s1.length() == s2.length() && (s1 + s1).contains(s2);
    }

    // 5. Basic run-length encoding
    static String compressString(String s) {
        StringBuilder sb = new StringBuilder();
        int count = 1;
        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) == s.charAt(i - 1)) {
                count++;
            } else {
                sb.append(s.charAt(i - 1)).append(count);
                count = 1;
            }
        }
        sb.append(s.charAt(s.length() - 1)).append(count);
        return sb.toString();
    }

    // 6. Print duplicate characters and their counts
    static void printDuplicateCharacters(String s) {
        Map<Character, Integer> map = new HashMap<>();
        for (char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getValue() > 1) {
                System.out.println(entry.getKey() + ": " + entry.getValue());
            }
        }
    }

    // 7. Check if string contains only digits
    static boolean containsOnlyDigits(String s) {
        return s.matches("d+");
    }

    // 8. Longest palindromic substring
    static String longestPalindrome(String s) {
        if (s == null || s.length() < 1) return "";
        int start = 0, end = 0;
        for (int i = 0; i < s.length(); i++) {
            int len1 = expandAroundCenter(s, i, i);
            int len2 = expandAroundCenter(s, i, i + 1);
            int len = Math.max(len1, len2);
            if (len > end - start) {
                start = i - (len - 1) / 2;
                end = i + len / 2;
            }
        }
        return s.substring(start, end + 1);
    }

    static int expandAroundCenter(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        return right - left - 1;
    }

    // 9. Valid palindrome ignoring non-alphanumeric
    static boolean isValidPalindrome(String s) {
        s = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        int left = 0, right = s.length() - 1;
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) return false;
            left++;
            right--;
        }
        return true;
    }

    // 10. Check if all characters are unique
    static boolean allUniqueCharacters(String s) {
        Set<Character> set = new HashSet<>();
        for (char c : s.toCharArray()) {
            if (!set.add(c)) return false;
        }
        return true;
    }
}
