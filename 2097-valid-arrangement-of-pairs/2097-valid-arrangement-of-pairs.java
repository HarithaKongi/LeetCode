
import java.util.*;

class Solution {
    Map<Integer, List<Integer>> map = new HashMap<>();
    List<int[]> result = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Integer> in = new HashMap<>();
        Map<Integer, Integer> out = new HashMap<>();

        // Build graph
        for (int[] p : pairs) {

            int start = p[0];
            int end = p[1];

            map.computeIfAbsent(start, k -> new ArrayList<>()).add(end);

            out.put(start, out.getOrDefault(start, 0) + 1);
            in.put(end, in.getOrDefault(end, 0) + 1);
        }

        // Find starting node
        int start = pairs[0][0];

        for (int node : out.keySet()) {

            int outDegree = out.getOrDefault(node, 0);
            int inDegree = in.getOrDefault(node, 0);

            if (outDegree - inDegree == 1) {
                start = node;
                break;
            }
        }

        // DFS
        dfs(start);

        // Reverse the result
        Collections.reverse(result);

        int[][] answer = new int[pairs.length][2];

        for (int i = 0; i < result.size(); i++) {
            answer[i] = result.get(i);
        }

        return answer;
    }

    void dfs(int node) {

        List<Integer> neighbours = map.get(node);

        while (neighbours != null && !neighbours.isEmpty()) {

            int next = neighbours.remove(neighbours.size() - 1);

            dfs(next);

            result.add(new int[]{node, next});
        }
    }
}
