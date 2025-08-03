public class Main {
    public static void main(String[] args) {
//        intersectionDetection();
//        removeNthNode();
//        findTwoSum();
//        moveZeroesTests();
//        mergeTests();
//        isPalindrome("racecar");
//        System.out.println(Character.toLowerCase('9'));
//        removeDuplicatesTests();
//        lengthOfLongestSubstringTests();
//        firstDuplicateTest();
//        mergeTest();
//        mergeTests();
//        rotateStringTry("ABCD");
//        reverseString("Feel the Trance");
//        reverseWords("Feel the Trance");
//        capitalize("feel the trance");
    }

//    String compression/decompression
    public static String compress(String s) {
        if (s == null || s.length() == 0) return "";

        StringBuilder compressed = new StringBuilder();
        int count = 1; // We always have at least one character

        // Traverse the string using two pointers
        for (int i = 1; i < s.length(); i++) {
            // If the current character is the same as the previous one
            if (s.charAt(i) == s.charAt(i - 1)) {
                count++; // Increase the count
            } else {
                // Otherwise, append the previous character and its count
                compressed.append(s.charAt(i - 1));
                compressed.append(count);
                count = 1; // Reset the count for the new character
            }
        }

        // Append the last character and its count
        compressed.append(s.charAt(s.length() - 1));
        compressed.append(count);

        // If the compressed string is not shorter than the original string, return the original
        return compressed.length() < s.length() ? compressed.toString() : s;
    }

    public static void compressTests() {
        String str = "aabcccccaaa";
        System.out.println("Original String: " + str);
        String compressed = compress(str);
        System.out.println("Compressed String: " + compressed);
    }

    public static String decompress(String compressed) {
        StringBuilder decompressed = new StringBuilder();
        int i = 0;

        while (i < compressed.length()) {
            char ch = compressed.charAt(i); // Current character
            i++; // Move to the number after the character
            int count = 0;

            // Extract the number (could be more than one digit)
            while (i < compressed.length() && Character.isDigit(compressed.charAt(i))) {
                count = count * 10 + (compressed.charAt(i) - '0');
                i++;
            }

            // Append the character `count` times to the result
            for (int j = 0; j < count; j++) {
                decompressed.append(ch);
            }
        }

        return decompressed.toString();
    }

    public static void decompressTests() {
        String compressed = "a2b1c5a3";
        System.out.println("Compressed String: " + compressed);
        String decompressed = decompress(compressed);
        System.out.println("Decompressed String: " + decompressed);
    }
}