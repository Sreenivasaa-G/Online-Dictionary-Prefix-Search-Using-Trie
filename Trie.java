import java.util.*;

public class Trie {
    private TrieNode root;

    public Trie() {
        root = new TrieNode();
    }

    // Insert word
    public void insert(String word) {
        word = word.toLowerCase();
        TrieNode current = root;

        for (char ch : word.toCharArray()) {
            current.children.putIfAbsent(ch, new TrieNode());
            current = current.children.get(ch);
        }

        current.isEndOfWord = true;
    }

    // Search full word
    public boolean search(String word) {
        word = word.toLowerCase();
        TrieNode node = getNode(word);
        return node != null && node.isEndOfWord;
    }

    // Prefix search (autocomplete)
    public List<String> startsWith(String prefix) {
        prefix = prefix.toLowerCase();
        List<String> results = new ArrayList<>();

        TrieNode node = getNode(prefix);
        if (node == null) return results;

        dfs(node, prefix, results);
        return results;
    }

    // Get node at end of prefix/word
    private TrieNode getNode(String word) {
        TrieNode current = root;

        for (char ch : word.toCharArray()) {
            if (!current.children.containsKey(ch))
                return null;
            current = current.children.get(ch);
        }
        return current;
    }

    // DFS traversal for suggestions
    private void dfs(TrieNode node, String prefix, List<String> results) {
        if (node.isEndOfWord)
            results.add(prefix);

        for (char ch : node.children.keySet()) {
            dfs(node.children.get(ch), prefix + ch, results);
        }
    }
}