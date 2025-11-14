package org.example;

import java.util.ArrayList;
import java.util.List;

public class KMPStringMatcher {

    private int[] computeLPS(String pattern) {
        int m = pattern.length();
        int[] lps = new int[m];
        int len = 0;
        int i = 1;

        while (i < m) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }
        return lps;
    }

    public List<Integer> search(String text, String pattern) {
        List<Integer> results = new ArrayList<>();
        int n = text.length();
        int m = pattern.length();

        if (m == 0) return results;
        if (n < m) return results;

        int[] lps = computeLPS(pattern);
        int i = 0;
        int j = 0;

        while (i < n) {
            if (pattern.charAt(j) == text.charAt(i)) {
                i++;
                j++;
            }

            if (j == m) {
                results.add(i - j);
                j = lps[j - 1];
            } else if (i < n && pattern.charAt(j) != text.charAt(i)) {
                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    i++;
                }
            }
        }

        return results;
    }

    public static void main(String[] args) {
        KMPStringMatcher kmp = new KMPStringMatcher();

        System.out.println("Test 1: " + kmp.search("hello world", "world"));
        System.out.println("Test 2: " + kmp.search("abcabcabc", "abc"));
        System.out.println("Test 3: " + kmp.search("mississippi", "iss"));
        System.out.println("Test 4: " + kmp.search("abcdef", "xyz"));
        System.out.println("Test 5: " + kmp.search("aaaaaa", "aa"));
    }
}
