class Solution {

    int[] parent;
    int[] size;

    // Find representative of a group
    int find(int x) {

        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }

    // Merge two groups
    void union(int x, int y) {

        int rootX = find(x);
        int rootY = find(y);

        if (rootX == rootY) {
            return;
        }

        // Union by size
        if (size[rootX] < size[rootY]) {
            int temp = rootX;
            rootX = rootY;
            rootY = temp;
        }

        parent[rootY] = rootX;
        size[rootX] += size[rootY];
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {

        parent = new int[n];
        size = new int[n];

        // Initially, everyone belongs to their own group
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int rootU = find(u);
            int rootV = find(v);

            // Already in the same group
            if (rootU == rootV) {
                result[i] = true;
                continue;
            }

            boolean allowed = true;

            // Check all restrictions
            for (int[] restriction : restrictions) {

                int a = restriction[0];
                int b = restriction[1];

                int rootA = find(a);
                int rootB = find(b);

                // Would merging these groups violate a restriction?
                if ((rootA == rootU && rootB == rootV) ||
                    (rootA == rootV && rootB == rootU)) {

                    allowed = false;
                    break;
                }
            }

            if (allowed) {
                union(rootU, rootV);
                result[i] = true;
            } else {
                result[i] = false;
            }
        }

        return result;
    }
}
