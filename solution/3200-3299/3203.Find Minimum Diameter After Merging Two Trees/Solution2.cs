// ============================================================================
// 3203. 合并两棵树后的最小直径 - 方法二：两次显式栈
//
// 【算法思路】
// 与方法一数学结论相同：合并后的最小直径为 max(d1, d2, ceil(d1/2) + ceil(d2/2) + 1)。
// 为避免当树退化为长度为 10^5 的长链时递归 DFS 发生栈溢出，改用显式栈迭代实现求最远点函数 farthest(start)。
// 对每棵树调用两次 farthest：先从节点 0 找到最远端点 a，再从 a 出发找到最远距离即为直径。
//
// 【图示推演】
//   farthest(0): 栈中维护 (当前节点 i, 父节点 fa, 距离 t)，弹出并压入邻接点，记录最大 t 及端点 a
//   farthest(a): 从直径一端 a 出发再次迭代遍历，记录的最大距离即为树直径
//   合并答案: max(d1, d2, (d1 + 1) / 2 + (d2 + 1) / 2 + 1)
//
// 【复杂度分析】
// 时间复杂度：O(n + m)，空间复杂度：O(n + m)，其中 n 和 m 分别为两棵树的节点数。
// ============================================================================

public class Solution {
    public int MinimumDiameterAfterMerge(int[][] edges1, int[][] edges2) {
        int d1 = TreeDiameter(edges1);
        int d2 = TreeDiameter(edges2);
        // 合并后最小直径为 max(d1, d2, r1 + r2 + 1)
        return Math.Max(Math.Max(d1, d2), (d1 + 1) / 2 + (d2 + 1) / 2 + 1);
    }

    public int TreeDiameter(int[][] edges) {
        int n = edges.Length + 1;
        List<int>[] g = new List<int>[n];
        for (int k = 0; k < n; ++k) {
            g[k] = new List<int>();
        }
        foreach (var e in edges) {
            int u = e[0], v = e[1];
            g[u].Add(v);
            g[v].Add(u);
        }
        // 两次调用显式栈 Farthest 求出树的直径
        int[] p = Farthest(g, 0);
        p = Farthest(g, p[1]);
        return p[0];
    }

    private int[] Farthest(List<int>[] g, int start) {
        int ans = 0, node = start;
        Stack<int[]> stk = new Stack<int[]>();
        stk.Push(new int[] { start, -1, 0 });
        // 显式栈迭代遍历，记录最远距离与节点
        while (stk.Count > 0) {
            int[] cur = stk.Pop();
            int i = cur[0], fa = cur[1], t = cur[2];
            if (ans < t) {
                ans = t;
                node = i;
            }
            foreach (int j in g[i]) {
                if (j != fa) {
                    stk.Push(new int[] { j, i, t + 1 });
                }
            }
        }
        return new int[] { ans, node };
    }
}
