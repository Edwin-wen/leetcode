// clang-format off
// ============================================================================
// 3313. 查找树中最后标记的节点 - 方法一：求树的直径 + DFS
// 【算法思路】
// 从节点 i 出发每秒向相邻节点扩散，最后被标记的节点即为树中距离 i 最远的节点。根据树的直径性质，树上任意节点的最远节点必然是树的某条直径的两个端点 a 或 b 之一。
// 因此做三次 DFS：第一次从 0 出发找到最远点 a（直径一端）；第二次从 a 出发求所有点到 a 的距离 dist2 并找到最远点 b（直径另一端）；第三次从 b 出发求所有点到 b 的距离 dist3。对每个节点 i，比较 dist2[i] 与 dist3[i]，取距离更远对应的端点即可。
// 【图示推演】
// edges = [[0,1],[0,2],[2,3],[2,4]]
// DFS1(0) -> 最远点 a = 3
// DFS2(3) -> dist2 = [2, 3, 1, 0, 2], 最远点 b = 1
// DFS3(1) -> dist3 = [1, 0, 2, 3, 3]
// 比较 dist2[i] > dist3[i]: i=0(2>1->3), i=1(3>0->3), i=2(1<2->1), i=3(0<3->1), i=4(2<3->1) => [3,3,1,1,1]
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为树节点数，三次 DFS 均为线性。
// 空间复杂度：O(n)，用于存储邻接表、距离数组与递归栈。
// ============================================================================
// clang-format on

class Solution {
    private List<Integer>[] g;

    public int[] lastMarkedNodes(int[][] edges) {
        int n = edges.length + 1;
        g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (var e : edges) {
            int u = e[0], v = e[1];
            g[u].add(v);
            g[v].add(u);
        }
        int[] dist1 = new int[n];
        dist1[0] = 0;
        // 第一次 DFS 从 0 出发确定直径一端 a
        dfs(0, -1, dist1);
        int a = maxNode(dist1);

        int[] dist2 = new int[n];
        dist2[a] = 0;
        // 第二次 DFS 从 a 出发求 dist2 并确定直径另一端 b
        dfs(a, -1, dist2);
        int b = maxNode(dist2);

        int[] dist3 = new int[n];
        dist3[b] = 0;
        dfs(b, -1, dist3);

        int[] ans = new int[n];
        for (int i = 0; i < n; ++i) {
            // 比较 dist2[i] 与 dist3[i]，取更远的直径端点
            ans[i] = dist2[i] > dist3[i] ? a : b;
        }
        return ans;
    }

    private void dfs(int i, int fa, int[] dist) {
        for (int j : g[i]) {
            if (j != fa) {
                dist[j] = dist[i] + 1;
                dfs(j, i, dist);
            }
        }
    }

    private int maxNode(int[] dist) {
        int mx = 0;
        for (int i = 0; i < dist.length; ++i) {
            if (dist[mx] < dist[i]) {
                mx = i;
            }
        }
        return mx;
    }
}
