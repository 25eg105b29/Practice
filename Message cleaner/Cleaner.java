import java.util.*;
import java.util.regex.Pattern;

public class Cleaner {
    private static void appendCleanedText(StringBuilder cleaned, String text) {
        for (int i = 0; i < text.length(); i++) {
            char character = text.charAt(i);
            if (Character.isLetter(character)) {
                cleaned.append(character);
            } else if (Character.isWhitespace(character)) {
                if (cleaned.length() > 0 && cleaned.charAt(cleaned.length() - 1) != ' ') {
                    cleaned.append(' ');
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StringBuilder input = new StringBuilder();

        while (scanner.hasNextLine()) {
            if (input.length() > 0) {
                input.append(' ');
            }
            input.append(scanner.nextLine());
        }

        String original = input.toString();
        String withoutLinks = Pattern.compile("(?i)\\b(?:https?://|www\\.)\\S+")
                .matcher(original)
                .replaceAll(" ");
        Pattern emailPattern = Pattern.compile("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}");
        java.util.regex.Matcher emailMatcher = emailPattern.matcher(withoutLinks);
        StringBuilder cleaned = new StringBuilder();
        int position = 0;

        while (emailMatcher.find()) {
            appendCleanedText(cleaned, withoutLinks.substring(position, emailMatcher.start()));
            if (cleaned.length() > 0 && !Character.isWhitespace(cleaned.charAt(cleaned.length() - 1))) {
                cleaned.append(' ');
            }
            cleaned.append(emailMatcher.group());
            cleaned.append(' ');
            position = emailMatcher.end();
        }
        appendCleanedText(cleaned, withoutLinks.substring(position));
        String cleanedText = cleaned.toString().trim().replaceAll("\\s+", " ");
        cleaned.setLength(0);
        cleaned.append(cleanedText);


        Map<String, Integer> wordFrequency = new LinkedHashMap<>();
        Map<Character, Integer> characterFrequency = new TreeMap<>();

        for (String word : cleaned.toString().toLowerCase(Locale.ROOT).split("\\s+")) {
            if (!word.isEmpty()) {
                wordFrequency.put(word, wordFrequency.getOrDefault(word, 0) + 1);
            }
        }

        for (int i = 0; i < cleaned.length(); i++) {
            char character = Character.toLowerCase(cleaned.charAt(i));
            if (Character.isLetter(character)) {
                characterFrequency.put(character,
                        characterFrequency.getOrDefault(character, 0) + 1);
            }
        }

        System.out.println("Original string: " + original);
        System.out.println("Updated string: " + cleaned);
        System.out.println("Word frequency:");
        for (Map.Entry<String, Integer> entry : wordFrequency.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
        System.out.println("Character frequency:");
        for (Map.Entry<Character, Integer> entry : characterFrequency.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}
