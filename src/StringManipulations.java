import java.util.Arrays;
import java.util.HashSet;

public class StringManipulations {

    public static void main(String[] args) {

    }

    public static boolean isAnagramUsingHistogram(String original, String toCheck) {
        final int ALPHABETS = 26;
        int[] characters = new int[ALPHABETS];

        original = original.toLowerCase();
        for(int i=0;i<original.length();i++) {
            characters[original.charAt(i) - 'a']++;
        }

        toCheck = toCheck.toLowerCase();
        for(int j=0;j<toCheck.length();j++) {
            int index = toCheck.charAt(j) - 'a';

            if(characters[index] == 0)
                return false;

            characters[index]--;
        }

        return true;
    }

    public static boolean isAnagramUsing(String original, String toCheck) {
        char[] originalArray = original.toLowerCase().toCharArray();
        char[] toCheckArray = toCheck.toLowerCase().toCharArray();

        Arrays.sort(originalArray);
        Arrays.sort(toCheckArray);

        return Arrays.equals(originalArray, toCheckArray);
    }

    public static boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            // Ignore non-alphanumeric characters
            if (!Character.isLetterOrDigit(s.charAt(left))) {
                left++;
                continue;
            }
            if (!Character.isLetterOrDigit(s.charAt(right))) {
                right--;
                continue;
            }

            // Check for mismatch (case-insensitive comparison)
            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }

    //    LongestSubstringWithoutRepeating - uses two pointers approach
    public static int lengthOfLongestSubstring(String s) {
        HashSet<Character> set = new HashSet<>();
        int left = 0, right = 0;
        int maxLength = 0;

        while (right < s.length()) {
            // If the character is not in the set, add it
            if (!set.contains(s.charAt(right))) {
                set.add(s.charAt(right));
                right++;
                maxLength = Math.max(maxLength, right - left);
            } else {
                // If the character is in the set, remove from left side of the window
                set.remove(s.charAt(left));
                left++;
            }
        }

        return maxLength;
    }
}
