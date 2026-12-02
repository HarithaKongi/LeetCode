class Solution {

    int[] parent;

    public int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    public void union(int a, int b) {
        int pa = find(a);
        int pb = find(b);

        if (pa != pb) {
            parent[pa] = pb;
        }
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {

        int n = s.length();

        parent = new int[n];

        // Step 1: Initialize DSU
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // Step 2: Connect the indices
        for (List<Integer> pair : pairs) {
            int a = pair.get(0);
            int b = pair.get(1);

            union(a, b);
        }

        // Step 3: Store characters group-wise
        Map<Integer, PriorityQueue<Character>> map = new HashMap<>();

        for (int i = 0; i < n; i++) {

            int root = find(i);

            map.putIfAbsent(root, new PriorityQueue<>());

            map.get(root).offer(s.charAt(i));
        }

        // Step 4: Build the smallest string
        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < n; i++) {

            int root = find(i);

            ans.append(map.get(root).poll());
        }

        return ans.toString();
    }
}