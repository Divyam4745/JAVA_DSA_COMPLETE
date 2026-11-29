
class Solution {

    int[] parent;
    int[] rank;

    // Find the ultimate parent
    public int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    // Union two components
    public void union(int x, int y) {
        int px = find(x);
        int py = find(y);

        if (px == py) return;

        if (rank[px] < rank[py]) {
            parent[px] = py;
        } 
        else if (rank[px] > rank[py]) {
            parent[py] = px;
        } 
        else {
            parent[py] = px;
            rank[px]++;
        }
    }

    public boolean[] friendRequests(int n, int[][] restrictions,
                                    int[][] requests) {

        parent = new int[n];
        rank = new int[n];

        // Initialize DSU
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] result = new boolean[requests.length];

        // Process each request
        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int pu = find(u);
            int pv = find(v);

            // Already friends
            if (pu == pv) {
                result[i] = true;
                continue;
            }

            boolean valid = true;

            // Check all restrictions
            for (int[] restriction : restrictions) {

                int x = find(restriction[0]);
                int y = find(restriction[1]);

                // Check whether merging violates restriction
                if ((x == pu && y == pv) ||
                    (x == pv && y == pu)) {

                    valid = false;
                    break;
                }
            }

            if (valid) {
                union(pu, pv);
                result[i] = true;
            } else {
                result[i] = false;
            }
        }

        return result;
    }
}
