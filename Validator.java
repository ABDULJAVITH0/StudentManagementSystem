// This class checks if a name/course text is valid.
// This is where the "Strings" concept is demonstrated.
public class Validator {

    // Returns true only if the text is NOT empty and NOT made up of only digits.
    public static boolean isValidName(String text) {
        if (text == null || text.trim().isEmpty()) {
            return false;
        }

        String trimmed = text.trim();

        // check every character - if ALL are digits, this is not a valid name
        for (int i = 0; i < trimmed.length(); i++) {
            if (!Character.isDigit(trimmed.charAt(i))) {
                return true; // found a non-digit character, so it's valid
            }
        }

        return false; // every character was a digit.
    }
}