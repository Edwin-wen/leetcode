// ============================================================================
// 3203. 合并两棵树后的最小直径 - 方法一：两次 DFS
//
// 【算法思路】
// 设两棵树的直径分别为 d1 和 d2。合并后新树的直径只可能来自两种情况：完全落在原树内部，即 max(d1, d2)；或跨越新连的边，此时最优策略是连接两棵树的中心（直径中点），长度为 ceil(d1/2) + ceil(d2/2) + 1。
// 因此问题转化为分别求两棵树的直径，最终返回 max(d1, d2, (d1 + 1) / 2 + (d2 + 1) / 2 + 1)。
// 求树直径采用经典的两次 DFS：先从任意节点 0 出发找到最远节点 a，再从 a 出发找到最远节点，其距离即为树的直径。
//
// 【图示推演】
// 以 edges1 = [[0,1],[0,2],[0,3]] (d1=2), edges2 = [[0,1]] (d2=1) 为例：
//   树 1: 0 为中心，半径 r1 = ceil(2/2) = 1
//   树 2: 0-1，半径 r2 = ceil(1/2) = 1
//   跨树最短直径: r1 + r2 + 1 = 1 + 1 + 1 = 3
//   最终答案: max(2, 1, 3) = 3
//
// 【复杂度分析】
// 时间复杂度：O(n + m)，空间复杂度：O(n + m)，其中 n 和 m 分别为两棵树的节点数。
// ============================================================================

public class Solution {
    private List<int>[] g;
    private int ans;
    private int a;

    public int MinimumDiameterAfterMerge(int[][] edges1, int[][] edges2) {
        int d1 = TreeDiameter(edges1);
        int d2 = TreeDiameter(edges2);
        // 合并后最小直径为 max(d1, d2, r1 + r2 + 1)
        return Math.Max(Math.Max(d1, d2), (d1 + 1) / 2 + (d2 + 1) / 2 + 1);
    }

    public int TreeDiameter(int[][] edges) {
        int n = edges.Length + 1;
        g = new List<int>[n];
        for (int k = 0; k < n; ++k) {
            g[k] = new List<int>();
        }
        ans = 0;
        a = 0;
        foreach (var e in edges) {
            int a = e[0], b = e[1];
            g[a].Add(b);
            g[b].Add(a);
        }
        Dfs(0, -1, 0);
        // 第一次 DFS 找最远端点 a，第二次从 a 出发求直径
        Dfs(a, -1, 0);
        return ans;
    }

    private void Dfs(int i, int fa, int t) {
        foreach (int j in g[i]) {
            if (j != fa) {
                Dfs(j, i, t + 1);
            }
        }
        if (ans < t) {
            ans = t;
            // 更新最远距离与最远节点
            a = i;
        }
    }
}
