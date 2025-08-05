import java.util.Scanner;

public class AnagramChecker {

    public static boolean areAnagrams(String text1, String text2) {

        if (text1.length() != text2.length()) {
            return false;
        }

        text1 = text1.toLowerCase().replaceAll("\\s+", "");
        text2 = text2.toLowerCase().replaceAll("\\s+", "");

        int[] freq1 = new int[26];
        int[] freq2 = new int[26];

        for (int i = 0; i < text1.length(); i++) {
            freq1[text1.charAt(i) - 'a']++;
            freq2[text2.charAt(i) - 'a']++;
        }

        for (int i = 0; i < 26; i++) {
            if (freq1[i] != freq2[i]) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first text: ");
        String text1 = sc.nextLine();

        System.out.print("Enter second text: ");
        String text2 = sc.nextLine();

        sc.close();

        boolean result = areAnagrams(text1, text2);

        System.out.println("\n--- Anagram Check Result ---");
        if (result) {
            System.out.println("The texts are anagrams.");
        } else {
            System.out.println("The texts are NOT anagrams.");
        }
    }
}
