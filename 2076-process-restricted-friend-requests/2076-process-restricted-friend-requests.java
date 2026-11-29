
class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {

        int[] parent = new int[n];

        // Initially, everyone is in their own group
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] result = new boolean[requests.length];

        // Process each friend request
        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int p1 = find(parent, u);
            int p2 = find(parent, v);

            // Already in the same group
            if (p1 == p2) {
                result[i] = true;
                continue;
            }

            boolean valid = true;

            // Check all restrictions
            for (int j = 0; j < restrictions.length; j++) {

                int x = restrictions[j][0];
                int y = restrictions[j][1];

                int r1 = find(parent, x);
                int r2 = find(parent, y);

                // Joining these groups violates a restriction
                if ((p1 == r1 && p2 == r2) ||
                    (p1 == r2 && p2 == r1)) {

                    valid = false;
                    break;
                }
            }

            if (valid) {
                parent[p1] = p2;
                result[i] = true;
            } else {
                result[i] = false;
            }
        }

        return result;
    }

    // Find with path compression
    private int find(int[] parent, int x) {

        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }

        return parent[x];
    }
}
