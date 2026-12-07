// clang-format off
// ============================================================================
// 2872. 可以被 K 整除连通块的最大数目 - 方法一：DFS
//
// 【算法思路】
// 题目保证整棵树的节点值总和能被 k 整除，因此每当某棵子树的节点值之和能被 k 整除时，断开其与父节点的边，剩余部分的和仍能被 k 整除。
// 从节点 0 出发做自底向上的 DFS，计算每个节点 i 的子树权值和 s。
// 每当 s % k == 0 时，说明该子树可以独立成为一个合法连通块，将答案加 1。
//
// 【图示推演】
// 示例：n = 5, edges = [[0,2],[1,2],[1,3],[2,4]], values = [1,8,1,4,4], k = 6
// 以 0 为根的树：0 - 2 - 1 - 3，且 2 - 4
// 子树 3: s = 4 (4%6!=0)
// 子树 1: s = 8 + 4 = 12 (12%6==0 => ans=1，可断开 1-2 边)
// 子树 4: s = 4 (4%6!=0)
// 子树 2: s = 1 + 12 + 4 = 17；子树 0: s = 1 + 17 = 18 (18%6==0 => ans=2)
//
// 【复杂度分析】
// - 时间复杂度 O(n)，每个节点和每条边恰好访问一次。
// - 空间复杂度 O(n)，用于存储邻接表及递归调用栈。
// ============================================================================
// clang-format on

class Solution {
    private int ans;
    private List<Integer>[] g;
    private int[] values;
    private int k;

    public int maxKDivisibleComponents(int n, int[][] edges, int[] values, int k) {
        g = new List[n];
        Arrays.setAll(g, i -> new ArrayList<>());
        for (int[] e : edges) {
            int a = e[0], b = e[1];
            g[a].add(b);
            g[b].add(a);
        }
        this.values = values;
        this.k = k;
        dfs(0, -1);
        return ans;
    }

    private long dfs(int i, int fa) {
        // 使用 long 防止子树权值和溢出
        long s = values[i];
        for (int j : g[i]) {
            if (j != fa) {
                // 递归累加所有子节点的子树权值和
                s += dfs(j, i);
            }
        }
        // 子树和能被 k 整除时，连通块数量加 1
        ans += s % k == 0 ? 1 : 0;
        return s;
    }
}
