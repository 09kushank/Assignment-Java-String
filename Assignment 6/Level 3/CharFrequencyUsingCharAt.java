import java.util.Scanner;

public class CharFrequencyUsingCharAt {

    public static String[][] getCharFrequencies(String text) {
        int[] freq = new int[256];
        boolean[] counted = new boolean[256];
        int len = text.length();

        for (int i = 0; i < len; i++) {
            char c = text.charAt(i);
            freq[c]++;
        }

        String[][] result = new String[len][2];
        int index = 0;

        for (int i = 0; i < len; i++) {
            char c = text.charAt(i);
            if (!counted[c]) {
                result[index][0] = Character.toString(c);
                result[index][1] = Integer.toString(freq[c]);
                counted[c] = true;
                index++;
            }
        }

        String[][] trimmed = new String[index][2];
        for (int i = 0; i < index; i++) {
            trimmed[i][0] = result[i][0];
            trimmed[i][1] = result[i][1];
        }

        return trimmed;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        String[][] frequencies = getCharFrequencies(input);
        System.out.println("Character Frequencies:");
        for (String[] entry : frequencies) {
            System.out.println("'" + entry[0] + "' = " + entry[1]);
        }
    }
}
