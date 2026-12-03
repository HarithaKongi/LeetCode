
import java.util.*;

class Solution {

    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {

        // Step 1: Assign separate groups to -1 items
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        // Step 2: Create graphs
        List<List<Integer>> groupGraph = new ArrayList<>();
        List<List<Integer>> itemGraph = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        int[] groupIndegree = new int[m];
        int[] itemIndegree = new int[n];

        // Step 3: Build graphs
        for (int i = 0; i < n; i++) {

            for (int prev : beforeItems.get(i)) {

                if (group[prev] == group[i]) {

                    itemGraph.get(prev).add(i);
                    itemIndegree[i]++;

                } else {

                    groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Step 4: Sort groups
        List<Integer> sortedGroups =
            topoSort(groupGraph, groupIndegree);

        if (sortedGroups.size() != m) {
            return new int[0];
        }

        // Step 5: Sort items
        List<Integer> sortedItems =
            topoSort(itemGraph, itemIndegree);

        if (sortedItems.size() != n) {
            return new int[0];
        }

        // Step 6: Store items group-wise
        List<List<Integer>> groups = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            groups.add(new ArrayList<>());
        }

        for (int item : sortedItems) {
            groups.get(group[item]).add(item);
        }

        // Step 7: Combine according to group order
        List<Integer> ans = new ArrayList<>();

        for (int g : sortedGroups) {
            ans.addAll(groups.get(g));
        }

        return ans.stream().mapToInt(Integer::intValue).toArray();
    }

    // Kahn's Topological Sorting
    private List<Integer> topoSort(
        List<List<Integer>> graph, int[] indegree) {

        Queue<Integer> q = new LinkedList<>();
        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0) {
                q.offer(i);
            }
        }

        while (!q.isEmpty()) {

            int curr = q.poll();
            result.add(curr);

            for (int next : graph.get(curr)) {

                indegree[next]--;

                if (indegree[next] == 0) {
                    q.offer(next);
                }
            }
        }

        return result;
    }
}