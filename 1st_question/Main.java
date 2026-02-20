import java.util.*;

class WordFreq {
    String word;
    int freq;

    WordFreq(String w, int f) {
        word = w;
        freq = f;
    }
}

class TrieNode {
    TrieNode[] children = new TrieNode[26];
    boolean isWord = false;

    // Min-heap → keeps only top 5 highest frequency words
    PriorityQueue<WordFreq> top5 =
            new PriorityQueue<>((a, b) ->
                    a.freq == b.freq ? b.word.compareTo(a.word) : a.freq - b.freq);
}

class AutocompleteSystem {

    private TrieNode root = new TrieNode();
    private Map<String, Integer> freqMap = new HashMap<>();

    // Insert word with frequency
    public void insert(String word, int frequency) {
        freqMap.put(word, freqMap.getOrDefault(word, 0) + frequency);

        TrieNode node = root;

        for (char c : word.toCharArray()) {
            int idx = c - 'a';
            if (node.children[idx] == null)
                node.children[idx] = new TrieNode();

            node = node.children[idx];
            updateTop5(node, word);
        }
        node.isWord = true;
    }

    // Maintain only top 5 frequent words at each node
    private void updateTop5(TrieNode node, String word) {
        int f = freqMap.get(word);

        // Remove old entry if exists
        node.top5.removeIf(w -> w.word.equals(word));

        node.top5.offer(new WordFreq(word, f));

        if (node.top5.size() > 5)
            node.top5.poll();  // remove lowest freq
    }

    // Return top 5 suggestions for prefix
    public List<String> getSuggestions(String prefix) {
        TrieNode node = root;

        for (char c : prefix.toCharArray()) {
            int idx = c - 'a';
            if (node.children[idx] == null)
                return new ArrayList<>(); // no suggestions
            node = node.children[idx];
        }

        // Convert heap → sorted list (high freq first)
        List<WordFreq> temp = new ArrayList<>(node.top5);
        temp.sort((a, b) -> b.freq - a.freq);

        List<String> result = new ArrayList<>();
        for (WordFreq wf : temp)
            result.add(wf.word);

        return result;
    }
}

public class Main {
    public static void main(String[] args) {

        AutocompleteSystem ac = new AutocompleteSystem();

        // Insert words with frequency
        ac.insert("apple", 100);
        ac.insert("app", 80);
        ac.insert("application", 60);
        ac.insert("apply", 20);
        ac.insert("appoint", 10);
        ac.insert("banana", 50);
        ac.insert("bat", 40);
        ac.insert("ball", 30);

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("Enter prefix (or type exit): ");
            String prefix = sc.nextLine();

            if (prefix.equals("exit")) break;

            List<String> suggestions = ac.getSuggestions(prefix);

            if (suggestions.isEmpty()) {
                System.out.println("No suggestions found.");
            } else {
                System.out.println("Top suggestions: " + suggestions);
            }
        }

        sc.close();
    }
}