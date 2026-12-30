class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if (hand.length % groupSize != 0) {
            return false;
        }

        // Count each card value, kept in sorted order
        TreeMap<Integer, Integer> count = new TreeMap<>();
        for (int card : hand) {
            count.put(card, count.getOrDefault(card, 0) + 1);
        }

        // Go through the card values from smallest to largest
        for (int start : count.keySet()) {
            int c = count.get(start);
            if (c == 0) {
                continue;                // already used up by earlier groups
            }

            // c groups must start at 'start': need c copies of start .. start+groupSize-1
            for (int j = 0; j < groupSize; j++) {
                int card = start + j;
                int have = count.getOrDefault(card, 0);
                if (have < c) {
                    return false;        // not enough of this card to finish the groups
                }
                count.put(card, have - c);
            }
        }

        return true;
    }
}