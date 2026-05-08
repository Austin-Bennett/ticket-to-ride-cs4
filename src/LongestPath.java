import java.util.*;

public class LongestPath {

    // Returns the length (in train cars) of the longest continuous route a player owns.
    // Uses DFS with backtracking: at each city we try every unvisited owned edge,
    // recurse, then un-mark it (classic exhaustive path search).
    public static int calculate(Player player, List<Route> allRoutes) {
        List<Route> owned = allRoutes.stream()
                .filter(r -> r.owner == player)
                .toList();
        if (owned.isEmpty()) return 0;

        // Cluster route endpoints into "cities" by proximity.
        // Two endpoints within THRESHOLD px are considered the same city.
        final float THRESHOLD = 60f;
        List<float[]> cities = new ArrayList<>();
        int[][] routeCities = new int[owned.size()][2]; // [routeIdx][0=cityA, 1=cityB]

        for (int i = 0; i < owned.size(); i++) {
            Route r = owned.get(i);
            float[] a = r.segments[0][0];                    // start of first segment
            float[] b = r.segments[r.segments.length - 1][1]; // end of last segment
            routeCities[i][0] = findOrAdd(cities, a, THRESHOLD);
            routeCities[i][1] = findOrAdd(cities, b, THRESHOLD);
        }

        // Build adjacency list: cityId -> list of {neighborCity, carCount, routeIndex}
        int n = cities.size();
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());

        for (int i = 0; i < owned.size(); i++) {
            int a = routeCities[i][0], b = routeCities[i][1];
            adj.get(a).add(new int[]{b, owned.get(i).length, i});
            adj.get(b).add(new int[]{a, owned.get(i).length, i});
        }

        // DFS from every city to find the globally longest simple path.
        boolean[] used = new boolean[owned.size()];
        int[] best = {0};
        for (int start = 0; start < n; start++) {
            dfs(adj, used, start, 0, best);
        }
        return best[0];
    }

    private static void dfs(List<List<int[]>> adj, boolean[] used,
                            int node, int dist, int[] best) {
        best[0] = Math.max(best[0], dist);
        for (int[] edge : adj.get(node)) {
            int neighbor = edge[0], weight = edge[1], idx = edge[2];
            if (!used[idx]) {
                used[idx] = true;
                dfs(adj, used, neighbor, dist + weight, best);
                used[idx] = false;
            }
        }
    }

    private static int findOrAdd(List<float[]> cities, float[] pt, float threshold) {
        for (int i = 0; i < cities.size(); i++) {
            float dx = cities.get(i)[0] - pt[0];
            float dy = cities.get(i)[1] - pt[1];
            if (dx * dx + dy * dy <= threshold * threshold) return i;
        }
        cities.add(pt);
        return cities.size() - 1;
    }
}
