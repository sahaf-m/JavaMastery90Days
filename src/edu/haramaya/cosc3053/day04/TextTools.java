
package edu.haramaya.cosc3053.day04;

import java.util.*;

public class TextTools {

    // TODO 4.1: Check whether a string is a palindrome
    // Ignore punctuation, spaces, and uppercase/lowercase differences.
    public static boolean isPalindrome(String input) {

        StringBuilder cleaned = new StringBuilder();

        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);

            if (Character.isLetterOrDigit(ch)) {
                cleaned.append(Character.toLowerCase(ch));
            }
        }

        String text = cleaned.toString();

        int left = 0;
        int right = text.length() - 1;

        while (left < right) {

            if (text.charAt(left) != text.charAt(right)) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }

    // TODO 4.2: Check whether two strings are anagrams
    // Uses a 26-element frequency array.
    public static boolean isAnagram(String s1, String s2) {

        s1 = s1.toLowerCase();
        s2 = s2.toLowerCase();

        if (s1.length() != s2.length()) {
            return false;
        }

        int[] freq = new int[26];

        for (int i = 0; i < s1.length(); i++) {
            freq[s1.charAt(i) - 'a']++;
            freq[s2.charAt(i) - 'a']--;
        }

        for (int count : freq) {
            if (count != 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        System.out.println(
                "Is 'A man, a plan, a canal: Panama!' Palindrome? "
                        + isPalindrome("A man, a plan, a canal: Panama!")
        );

        System.out.println(
                "Are 'Listen' and 'Silent' Anagrams? "
                        + isAnagram("Listen", "Silent")
        );
    }
}
