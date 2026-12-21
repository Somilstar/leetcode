class WordDictionary {

    private class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isEnd = false;
    }

    private TrieNode root;

    public WordDictionary() {
        root = new TrieNode();
    }

    // Exactly the same as insert() in problem 208
    public void addWord(String word) {
        TrieNode node = root;
        for (char c : word.toCharArray()) {
            int i = c - 'a';
            if (node.children[i] == null) {
                node.children[i] = new TrieNode();
            }
            node = node.children[i];
        }
        node.isEnd = true;
    }

    public boolean search(String word) {
        return dfs(word, 0, root);
    }

    // Can word[i..end] be matched starting from 'node'?
    private boolean dfs(String word, int i, TrieNode node) {
        // Used up all letters: a match only if a word ends here
        if (i == word.length()) {
            return node.isEnd;
        }

        char c = word.charAt(i);

        if (c == '.') {
            // Dot: try EVERY existing child
            for (TrieNode child : node.children) {
                if (child != null && dfs(word, i + 1, child)) {
                    return true;     // one branch worked, so we're done
                }
            }
            return false;            // no branch worked
        } else {
            // Normal letter: only one path to follow
            TrieNode child = node.children[c - 'a'];
            if (child == null) {
                return false;        // letter not found
            }
            return dfs(word, i + 1, child);
        }
    }
}

/**
 * Your WordDictionary object will be instantiated and called as such:
 * WordDictionary obj = new WordDictionary();
 * obj.addWord(word);
 * boolean param_2 = obj.search(word);
 */