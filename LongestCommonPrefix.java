public class Main {

    public static String longestCommonPrefix(String[] strs) {

        // Take the first string
        String first = strs[0];

        // Check every character of the first string
        for (int i = 0; i < first.length(); i++) {

            // Current character
            char ch = first.charAt(i);

            // Compare with all other strings
            for (int j = 1; j < strs.length; j++) {

                // If string is too short
                // OR character is different
                if (i >= strs[j].length() ||
                    strs[j].charAt(i) != ch) {

                    return first.substring(0, i);
                }
            }
        }

        return first;
    }

    public static void main(String[] args) {

        String[] strs = {"flower", "flow", "flight"};

        String answer = longestCommonPrefix(strs);

        System.out.println("Longest Common Prefix: " + answer);
    }
}