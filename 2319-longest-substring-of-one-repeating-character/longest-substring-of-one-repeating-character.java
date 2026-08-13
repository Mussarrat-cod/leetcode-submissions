class Solution {
    static class SegmentTree {
        int n;
        int[] prefixLen;
        int[] suffixLen;
        int[] maxLen;
        char[] leftChar;
        char[] rightChar;

        public SegmentTree(String s) {
            this.n = s.length();
            prefixLen = new int[4 * n];
            suffixLen = new int[4 * n];
            maxLen = new int[4 * n];
            leftChar = new char[4 * n];
            rightChar = new char[4 * n];

            build(1, 0, n - 1, s.toCharArray());
        }

        private void pushUp(int node, int l, int r, int mid) {
            int leftChild = 2 * node;
            int rightChild = 2 * node + 1;
            int leftSize = mid - l + 1;
            int rightSize = r - mid;

            leftChar[node] = leftChar[leftChild];
            rightChar[node] = rightChar[rightChild];

            // Base max length from children
            maxLen[node] = Math.max(maxLen[leftChild], maxLen[rightChild]);

            // Combine across boundary if adjacent characters match
            if (rightChar[leftChild] == leftChar[rightChild]) {
                maxLen[node] = Math.max(maxLen[node], suffixLen[leftChild] + prefixLen[rightChild]);
            }

            // Combine prefix length
            prefixLen[node] = prefixLen[leftChild];
            if (prefixLen[leftChild] == leftSize && rightChar[leftChild] == leftChar[rightChild]) {
                prefixLen[node] += prefixLen[rightChild];
            }

            // Combine suffix length
            suffixLen[node] = suffixLen[rightChild];
            if (suffixLen[rightChild] == rightSize && rightChar[leftChild] == leftChar[rightChild]) {
                suffixLen[node] += suffixLen[leftChild];
            }
        }

        private void build(int node, int l, int r, char[] chars) {
            if (l == r) {
                prefixLen[node] = 1;
                suffixLen[node] = 1;
                maxLen[node] = 1;
                leftChar[node] = chars[l];
                rightChar[node] = chars[l];
                return;
            }

            int mid = l + (r - l) / 2;
            build(2 * node, l, mid, chars);
            build(2 * node + 1, mid + 1, r, chars);
            pushUp(node, l, r, mid);
        }

        public void update(int node, int l, int r, int idx, char ch) {
            if (l == r) {
                leftChar[node] = ch;
                rightChar[node] = ch;
                return;
            }

            int mid = l + (r - l) / 2;
            if (idx <= mid) {
                update(2 * node, l, mid, idx, ch);
            } else {
                update(2 * node + 1, mid + 1, r, idx, ch);
            }

            pushUp(node, l, r, mid);
        }

        public int getMaxLen() {
            return maxLen[1];
        }
    }

    public int[] longestRepeating(String s, String queryCharacters, int[] queryIndices) {
        int k = queryIndices.length;
        int[] ans = new int[k];
        SegmentTree tree = new SegmentTree(s);

        for (int i = 0; i < k; i++) {
            tree.update(1, 0, s.length() - 1, queryIndices[i], queryCharacters.charAt(i));
            ans[i] = tree.getMaxLen();
        }

        return ans;
    }
}