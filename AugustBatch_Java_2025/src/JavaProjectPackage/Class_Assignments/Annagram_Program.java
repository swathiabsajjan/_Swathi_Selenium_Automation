package JavaProjectPackage.Class_Assignments;

import java.util.Arrays;

public class Annagram_Program {
    public static void main(String[] args) {
        String s1 = "listen";
        String s2 = "silent";

        // Convert to lowercase to ignore case differences
        s1 = s1.toLowerCase();
        s2 = s2.toLowerCase();

        // Check length first
        if (s1.length() != s2.length()) 
        {
            System.out.println("The given strings are not anagrams");
            return;
        }

        // Convert to char arrays and sort
        char[] arr1 = s1.toCharArray();
        char[] arr2 = s2.toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        // Compare sorted arrays
        if (Arrays.equals(arr1, arr2)) {
            System.out.println("The given strings are anagrams");
        } else {
            System.out.println("The given strings are not anagrams");
        }
    }
}
