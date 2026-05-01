import java.io.*;
import java.util.*;

public class DictionaryApp {

    public static void main(String[] args) {
        Trie trie = new Trie();
        Scanner sc = new Scanner(System.in);

        loadDictionary(trie);

        while (true) {
            System.out.println("\n==== ONLINE DICTIONARY ====");
            System.out.println("1. Insert Word");
            System.out.println("2. Search Word");
            System.out.println("3. Prefix Search (Autocomplete)");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter word to insert: ");
                    String word = sc.nextLine().toLowerCase();

                    if (!trie.search(word)) {
                        trie.insert(word);
                        saveWordToFile(word);
                        System.out.println("Word inserted successfully!");
                    } else {
                        System.out.println("Word already exists!");
                    }
                    break;

                case 2:
                    System.out.print("Enter word to search: ");
                    String searchWord = sc.nextLine();

                    if (trie.search(searchWord))
                        System.out.println("Word FOUND in dictionary.");
                    else
                        System.out.println("Word NOT found.");
                    break;

                case 3:
                    System.out.print("Enter prefix: ");
                    String prefix = sc.nextLine();

                    List<String> suggestions = trie.startsWith(prefix);

                    if (suggestions.isEmpty()) {
                        System.out.println("No suggestions found.");
                    } else {
                        System.out.println("Suggestions:");
                        for (String s : suggestions)
                            System.out.println("- " + s);
                    }
                    break;

                case 4:
                    System.out.println("Exiting...");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // 🔹 Load words from file
    private static void loadDictionary(Trie trie) {
        try {
            File file = new File("words.txt");

            if (!file.exists()) {
                System.out.println("words.txt not found. Creating new file...");
                file.createNewFile();
                return;
            }

            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;

            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty())
                    trie.insert(line.trim());
            }

            br.close();
            System.out.println("Dictionary loaded from file.");

        } catch (IOException e) {
            System.out.println("Error reading file.");
        }
    }

    // 🔹 Save new word to file
    private static void saveWordToFile(String word) {
        try {
            File file = new File("words.txt");

        // Create file if not exists
            if (!file.exists()) {
                file.createNewFile();
            }

            List<String> words = new ArrayList<>();

        // Read existing words
            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    words.add(line.trim().toLowerCase());
                }
            }
            br.close();

        // Add new word if not already present
            if (!words.contains(word.toLowerCase())) {
                words.add(word.toLowerCase());
            }

        // Sort words alphabetically
            Collections.sort(words);

        // Rewrite file (overwrite mode)
            BufferedWriter bw = new BufferedWriter(new FileWriter(file, false));

            for (String w : words) {
                bw.write(w);
                bw.newLine();
            }

            bw.close();

        } catch (IOException e) {
            System.out.println("Error saving word: " + e.getMessage());
        }
    }
}