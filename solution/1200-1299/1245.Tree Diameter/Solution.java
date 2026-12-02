// clang-format off
// ============================================================================
// 1245. 树的直径 - 方法一：两次 DFS
//
// 【算法思路】
// 树的直径是无向树中最长简单路径的边数。根据树的直径性质：从树上任意节点出发，距离其最远的节点必然是某条直径的一个端点。
// 先根据 edges 建立无向邻接表 g；第一次从节点 0 出发执行 DFS（携带父节点 fa 防止走回头路），找到最远节点 a。
// 第二次从端点 a 出发再次执行 DFS，所能到达的最大距离 ans 即为整棵树的直径。
//
// 【图示推演】
// edges = [[0,1],[1,2],[2,3],[1,4],[4,5]]
// 第 1 次 DFS(0): 距离 0->1(1)->2(2)->3(3), 0->1->4(2)->5(3) -> 最远端点 a = 3 (或 5)
// 第 2 次 DFS(3): 3->2(1)->1(2)->4(3)->5(4) -> 最大距离 ans = 4
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为树中节点数，建图与两次 DFS 均各访问每个节点一次。
// 空间复杂度：O(n)，用于存储邻接表与递归调用栈。
// ============================================================================
// clang-format on

class Solution {
    private List<Integer>[] g;
    private int ans;
    private int a;

    public int treeDiameter(int[][] edges) {
        int n = edges.length + 1;
        g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (var e : edges) {
            // 建立无向树的邻接表表示
            int a = e[0], b = e[1];
            g[a].add(b);
            g[b].add(a);
        }
        // 第一次 DFS 从 0 找到直径一端 a，第二次从 a 求出直径
        dfs(0, -1, 0);
        dfs(a, -1, 0);
        return ans;
    }

    private void dfs(int i, int fa, int t) {
        for (int j : g[i]) {
            if (j != fa) {
                dfs(j, i, t + 1);
            }
        }
        // 更新最大距离 ans 与最远节点 a
        if (ans < t) {
            ans = t;
            a = i;
        }
    }
}
