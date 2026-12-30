class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> words = new HashSet<>(wordList);     // fast lookups
        if (!words.contains(endWord)) {
            return 0;                                    // endWord must be in the list
        }

        Queue<String> queue = new LinkedList<>();
        queue.offer(beginWord);
        words.remove(beginWord);                         // mark visited (if it's in the list)

        int length = 1;                                  // beginWord counts as 1 word

        while (!queue.isEmpty()) {
            int size = queue.size();                     // all words at this distance

            for (int i = 0; i < size; i++) {
                String word = queue.poll();
                if (word.equals(endWord)) {
                    return length;
                }

                // Try changing each position to every letter
                char[] chars = word.toCharArray();
                for (int pos = 0; pos < chars.length; pos++) {
                    char original = chars[pos];

                    for (char c = 'a'; c <= 'z'; c++) {
                        if (c == original) continue;
                        chars[pos] = c;
                        String next = new String(chars);

                        if (words.contains(next)) {
                            words.remove(next);          // mark visited
                            queue.offer(next);
                        }
                    }

                    chars[pos] = original;               // put the letter back
                }
            }
            length++;                                    // next level = one more word
        }

        return 0;                                        // endWord was never reached
    }
}