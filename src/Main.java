import java.util.ArrayList;
import java.util.List;

public class Main {

    /**
     * Parses a CSV string into a list of string arrays.
     * This parser correctly handles quoted fields, commas within quoted fields,
     * and escaped double-quotes ("").
     *
     * @param csvData The raw CSV data as a single string.
     * @return A list where each element is a String[] representing a record (line).
     */
    public static List<String[]> parseCSV(String csvData) {
        List<String[]> records = new ArrayList<>();

        // 1. FIX: Split lines using a regex that handles both \n and \r\n (Windows)
        String[] lines = csvData.split("\\r?\\n");

        for (String line : lines) {
            if (line.trim().isEmpty()) {
                continue; // Skip empty lines
            }
            records.add(parseCsvLine(line));
        }

        return records;
    }

    /**
     * A state-machine parser for a single CSV line.
     */
    private static String[] parseCsvLine(String line) {
        List<String> fields = new ArrayList<>();
        StringBuilder currentField = new StringBuilder();
        boolean inQuotes = false;

        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);

            if (inQuotes) {
                // We are inside a quoted field
                if (c == '"') {
                    if (i + 1 < line.length() && line.charAt(i + 1) == '"') {
                        // This is an escaped quote (""), treat it as a single "
                        currentField.append('"');
                        i++; // Skip the next quote
                    } else {
                        // This is the closing quote
                        inQuotes = false;
                    }
                } else {
                    // A normal character inside quotes
                    currentField.append(c);
                }
            } else {
                // We are outside a quoted field
                if (c == '"') {
                    // This is the opening quote
                    inQuotes = true;
                } else if (c == ',') {
                    // This is the field separator
                    fields.add(currentField.toString());
                    currentField.setLength(0); // Reset for the next field
                } else {
                    // A normal character (handles untrimmed spaces too)
                    currentField.append(c);
                }
            }
        }

        // Add the last field
        fields.add(currentField.toString());

        // The original code implicitly trimmed fields by removing all quotes.
        // A better approach is to trim whitespace from non-quoted fields.
        // This current parser correctly handles quotes, so we just return the array.
        // If trimming is desired, it should be done *before* adding to the list.
        // For simplicity, this parser assumes whitespace is part of the data
        // unless it's handled by the `inQuotes` logic.

        return fields.toArray(new String[0]);
    }

    // --- Example Main Method to Test ---
    public static void main(String[] args) {
        String testData = "id,name,city,description\n" +
                "1,\"Doe, John\",\"New York\",\"A \"\"cool\"\" guy\"\n" +
                "2,\"Smith, Jane\",Chicago,\"Handles, commas, and quotes\"\n" +
                "3,Peter,," + // Test empty field
                "4,\"Jones, \"\"Pete\"\"\",,\"Another test\"";


        List<String[]> records = parseCSV(testData);

        for (String[] record : records) {
            System.out.println(java.util.Arrays.toString(record));
        }
    }
}