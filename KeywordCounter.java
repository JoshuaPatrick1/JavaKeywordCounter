import java.io.*;
import java.util.*;

public class KeywordCounter {

    // Java keywords list
    private static final String[] keywords = {
        "abstract", "assert", "boolean", "break", "byte", "case", "catch", "char",
        "class", "const", "continue", "default", "do", "double", "else", "enum",
        "extends", "final", "finally", "float", "for", "goto", "if", "implements",
        "import", "instanceof", "int", "interface", "long", "native", "new",
        "package", "private", "protected", "public", "return", "short", "static",
        "strictfp", "super", "switch", "synchronized", "this", "throw", "throws",
        "transient", "try", "void", "volatile", "while"
    };

    private String fileName;

    public KeywordCounter(String fileName) {
        this.fileName = fileName;
    }

    public int countKeywords() {
        Set<String> keywordSet = new HashSet<>(Arrays.asList(keywords));
        int count = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            boolean inBlockComment = false;

            while ((line = reader.readLine()) != null) {
                // Remove string literals
                line = line.replaceAll("\".*?\"", "");

                // Handle block comments
                if (inBlockComment) {
                    if (line.contains("*/")) {
                        inBlockComment = false;
                        line = line.substring(line.indexOf("*/") + 2);
                    } else {
                        continue; // skip entire line
                    }
                }

                // Remove line comments
                if (line.contains("//")) {
                    line = line.substring(0, line.indexOf("//"));
                }

                // Detect start of block comment
                if (line.contains("/*")) {
                    inBlockComment = true;
                    line = line.substring(0, line.indexOf("/*"));
                }

                // Tokenize remaining code
                String[] tokens = line.split("\\W+");
                for (String token : tokens) {
                    if (keywordSet.contains(token)) {
                        count++;
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        return count;
    }

    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: java KeywordCounter <source-file>");
            return;
        }

        KeywordCounter counter = new KeywordCounter(args[0]);
        int total = counter.countKeywords();
        System.out.println("Total keywords: " + total);
    }
}

