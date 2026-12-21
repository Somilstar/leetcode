class Trie {

    // One node of the trie
    private class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isEnd = false;
    }

    private TrieNode root;

    public Trie() {
        root = new TrieNode();   // root is empty and represents ""
    }

    // Walk down letter by letter, creating nodes if missing
    public void insert(String word) {
        TrieNode node = root;
        for (char c : word.toCharArray()) {
            int i = c - 'a';
            if (node.children[i] == null) {
                node.children[i] = new TrieNode();
            }
            node = node.children[i];
        }
        node.isEnd = true;       // mark the end of the word
    }

    // The path must exist AND a word must end there
    public boolean search(String word) {
        TrieNode node = findNode(word);
        return node != null && node.isEnd;
    }

    // The path just needs to exist
    public boolean startsWith(String prefix) {
        return findNode(prefix) != null;
    }

    // Helper: follow the letters and return the last node, or null if the path breaks
    private TrieNode findNode(String s) {
        TrieNode node = root;
        for (char c : s.toCharArray()) {
            int i = c - 'a';
            if (node.children[i] == null) {
                return null;     // a letter is missing, so the path doesn't exist
            }
            node = node.children[i];
        }
        return node;
    }
}

/**
 * Your Trie object will be instantiated and called as such:
 * Trie obj = new Trie();
 * obj.insert(word);
 * boolean param_2 = obj.search(word);
 * boolean param_3 = obj.startsWith(prefix);
 */