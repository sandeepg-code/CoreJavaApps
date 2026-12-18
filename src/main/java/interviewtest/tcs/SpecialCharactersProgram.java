package interviewtest.tcs;

/**
 * Q. Find the special Characters from the string.
 *      Here, special characters is something which is non-alphabetic and non-numeric.
 *
 * Q. Print the string without special characters.
 */
public class SpecialCharactersProgram {

    public static void main(String[] args) {
        String s = "CloudTech#@!";

        findSpecialCharacterCount(s);
        printStringWithoutSpecialCharacters(s);
    }

    private static void findSpecialCharacterCount(String s) {
        int count = 0;

        for (int i=0; i<s.length(); i++) {
            if (!Character.isDigit(s.charAt(i)) && !Character.isLetter(s.charAt(i)) && !Character.isWhitespace(s.charAt(i))) {
                count++;
            }
        }

        if (count == 0) {
            System.out.println("There are no special characters in String");
        } else {
            System.out.println("Special Characters found: " + count);
        }
    }

    private static void printStringWithoutSpecialCharacters(String s) {
        int count = 0;
        String specialCharacterRemoved = "";
        for (int i=0; i<s.length(); i++) {
            if (!Character.isDigit(s.charAt(i)) && !Character.isLetter(s.charAt(i)) && !Character.isWhitespace(s.charAt(i))) {
                count++;
            } else {
                specialCharacterRemoved = specialCharacterRemoved + s.charAt(i);
            }
        }

        /*if (count == 0) {
            System.out.println("There are no special characters in String");
        } else {
            System.out.println("Special Characters found: " + count);
        }*/
        System.out.println("Special Characters removed: " + specialCharacterRemoved);
    }
}
