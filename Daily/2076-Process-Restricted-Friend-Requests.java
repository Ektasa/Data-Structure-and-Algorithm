class Solution {
    int[] parent;
    int[] rank;

    public boolean[] friendRequests(int n, int[][] rest, int[][] req) {
        parent = new int[n];
        for (int i = 0; i<n; i++)
            parent[i] = i;
        rank = new int[n];

        boolean[] res = new boolean[req.length];

        for (int i = 0; i<req.length; i++) {
            int u = req[i][0];
            int v = req[i][1];
            if (isRestricted(u, v, rest))
                continue;

            int u_p = find(u);
            int v_p = find(v);

            if (!isRestricted(u_p, v_p, rest)) {
                union(u, v);
                res[i] = true;
            }
        }
        return res;
    }

    private boolean isRestricted(int u, int v, int[][] rest) {
        for (var restrict : rest) {
            int x = restrict[0];
            int y = restrict[1];
            int xP = find(x);
            int yP = find(y);
            if ((xP == u && yP == v) || (xP == v && yP == u))
                return true;
        }
        return false;
    } 

    private int find(int i) {
        if (i == parent[i])
            return i;
        return parent[i] = find(parent[i]);
    }

    private void union(int u, int v) {
        int uP = find(u);
        int vP = find(v);

        if (uP == vP)
            return;
        
        if (rank[uP] > rank[vP]) {
            parent[vP] = uP;
        } else if (rank[vP] > rank[uP]) {
            parent[uP] = vP;
        } else {
            parent[vP] = uP;
            rank[uP]++;
        }
    }
}