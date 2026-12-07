
class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, List<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> degree = new HashMap<>();

        for (int[] p : pairs) {
            graph.computeIfAbsent(p[0], k -> new ArrayList<>()).add(p[1]);

            degree.put(p[0], degree.getOrDefault(p[0], 0) + 1);
            degree.put(p[1], degree.getOrDefault(p[1], 0) - 1);
        }

        int start = pairs[0][0];

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        List<int[]> result = new ArrayList<>();
        dfs(start, graph, result);

        Collections.reverse(result);

        return result.toArray(new int[result.size()][]);
    }

    private void dfs(int node, Map<Integer, List<Integer>> graph,
                     List<int[]> result) {

        List<Integer> edges = graph.get(node);

        while (edges != null && !edges.isEmpty()) {
            int next = edges.remove(edges.size() - 1);
            dfs(next, graph, result);
            result.add(new int[]{node, next});
        }
    }
}
