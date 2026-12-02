// clang-format off
// ============================================================================
// 2538. 最大价值和与最小价值和的差值 - 方法一：树形 DP（递归）
// 【算法思路】
// 由于所有节点价值均为正整数，以 root 为根的最小价值路径必为仅含 root 自身的单点路径，因此最大开销等价于「树上某条路径的价值和减去其一个端点的价值」。
// 采用树形 DP，dfs(i, fa) 返回子树 i 中从 i 出发的两条最大向下路径和：a（保留远端端点，初始 price[i]）和 b（去掉远端端点，初始 0）。遍历每个子节点 j 返回 (c, d) 时，经过 i 的合法路径可由「已遍历分支的 a + 当前分支的 d」或「已遍历分支的 b + 当前分支的 c」拼成，据此更新全局最大开销 ans，再更新 a 和 b。
// 【图示推演】
// 以 n=3, edges=[[0,1],[1,2]], price=[1,1,1] 为例（根 0）：
//   叶节点 2：返回 (a=1, b=0)
//   节点 1：合并孩子 2 (c=1, d=0) -> ans=max(0, 1+0, 0+1)=1 -> 返回 (a=2, b=1)
//   节点 0：合并孩子 1 (c=2, d=1) -> ans=max(1, 1+1, 0+2)=2 -> 返回 2。
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点与边访问一次；空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
    private List<Integer>[] g;
    private long ans;
    private int[] price;

    public long maxOutput(int n, int[][] edges, int[] price) {
        g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (var e : edges) {
            int a = e[0], b = e[1];
            g[a].add(b);
            g[b].add(a);
        }
        this.price = price;
        dfs(0, -1);
        return ans;
    }

    private long[] dfs(int i, int fa) {
        // a 为不删端点的最大向下路径和，b 为删去远端端点的最大向下路径和
        long a = price[i], b = 0;
        for (int j : g[i]) {
            if (j != fa) {
                var e = dfs(j, i);
                long c = e[0], d = e[1];
                // 用「已遍历分支 + 当前子树」拼接经过 i 且恰好删去一个端点的路径
                ans = Math.max(ans, Math.max(a + d, b + c));
                // 更新以 i 为起点的两条最大向下路径和
                a = Math.max(a, price[i] + c);
                b = Math.max(b, price[i] + d);
            }
        }
        return new long[] {a, b};
    }
}
