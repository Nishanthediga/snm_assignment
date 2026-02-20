import java.util.*;

class Main {

    static int time = 0;

    public static void dfs(int u, int parent,
                           List<List<Integer>> graph,
                           int[] disc, int[] low,
                           boolean[] visited,
                           List<List<Integer>> bridges) {

        visited[u] = true;
        disc[u] = low[u] = time++;

        for (int v : graph.get(u)) {

            if (v == parent) continue;   // ignore parent edge

            if (!visited[v]) {
                dfs(v, u, graph, disc, low, visited, bridges);

                // update low value
                low[u] = Math.min(low[u], low[v]);

                // Bridge condition
                if (low[v] > disc[u]) {
                    bridges.add(Arrays.asList(u, v));
                }
            }
            else {
                // back edge
                low[u] = Math.min(low[u], disc[v]);
            }
        }
    }

    public static List<List<Integer>> findBridges(int V, List<List<Integer>> graph) {

        int[] disc = new int[V];
        int[] low = new int[V];
        boolean[] visited = new boolean[V];

        List<List<Integer>> bridges = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                dfs(i, -1, graph, disc, low, visited, bridges);
            }
        }

        return bridges;
    }

    public static void main(String[] args) {

        int V = 4;

        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            graph.add(new ArrayList<>());
        }

        // Add edges (undirected)
        graph.get(0).add(1);
        graph.get(1).add(0);

        graph.get(1).add(2);
        graph.get(2).add(1);

        graph.get(1).add(3);
        graph.get(3).add(1);

        List<List<Integer>> bridges = findBridges(V, graph);

        System.out.println("Critical Links (Bridges):");
        for (List<Integer> edge : bridges) {
            System.out.println(edge.get(0) + " - " + edge.get(1));
        }
    }
}