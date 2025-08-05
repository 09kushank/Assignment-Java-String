import java.util.Scanner;

public class FrequencyUsingUniqueCharacters {

    public static int getLength(String text) {
        int length = 0;
        try {
            while (true) {
                text.charAt(length);
                length++;
            }
        } catch (Exception e) {
            return length;
        }
    }

    public static char[] getUniqueCharacters(String text) {
        int len = getLength(text);
        char[] unique = new char[len];
        int index = 0;

        for (int i = 0; i < len; i++) {
            char ch = text.charAt(i);
            boolean isUnique = true;

            for (int j = 0; j < i; j++) {
                if (text.charAt(j) == ch) {
                    isUnique = false;
                    break;
                }
            }

            if (isUnique) {
                unique[index++] = ch;
            }
        }

        char[] result = new char[index];
        for (int i = 0; i < index; i++) {
            result[i] = unique[i];
        }
        return result;
    }

    public static String[][] getFrequencies(String text) {
        int[] freq = new int[256]; // ASCII
        int len = getLength(text);

        for (int i = 0; i < len; i++) {
            freq[text.charAt(i)]++;
        }

        char[] uniqueChars = getUniqueCharacters(text);
        String[][] result = new String[uniqueChars.length][2];

        for (int i = 0; i < uniqueChars.length; i++) {
            result[i][0] = Character.toString(uniqueChars[i]);
            result[i][1] = Integer.toString(freq[uniqueChars[i]]);
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        String[][] frequencies = getFrequencies(input);

        System.out.println("Character Frequencies:");
        for (String[] entry : frequencies) {
            System.out.println("'" + entry[0] + "' = " + entry[1]);
        }
    }
}
