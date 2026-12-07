// clang-format off
// ============================================================================
// 2920. 收集所有金币可获得的最大积分 - 方法一：记忆化搜索
//
// 【算法思路】
// 每个节点有两种收集方式：方案一得 (coins[i] >> j) - k 且子节点位移 j 不变；方案二得 coins[i] >> (j + 1) 且子节点位移变为 j + 1。
// 由于 coins[i] <= 10^4 < 2^14，右移达到 14 次后所有金币均归零，因此状态空间仅为 n * 15。设计 dfs(i, fa, j) 并用数组 f[i][j] 记忆化，自顶向下求根节点 dfs(0, -1, 0) 即可。
//
// 【图示推演】
// 以链 0-1-2-3, coins = [10, 10, 3, 3], k = 5 为例：
//   节点 0 (j=0): 选方案一得 10-5=5，子节点 1 用 j=0
//   节点 1 (j=0): 选方案一得 10-5=5，子节点 2 用 j=0
//   节点 2 (j=0): 选方案二得 3>>1=1，子节点 3 用 j=1
//   节点 3 (j=1): 选方案二得 3>>2=0（优于 (3>>1)-5=-4）
//   总积分 = 5 + 5 + 1 + 0 = 11
//
// 【复杂度分析】
// 时间复杂度：O(n log M)，其中 n 为节点数，M <= 10^4 为最大金币数（log M <= 14）。
// 空间复杂度：O(n log M)，用于存储邻接表、记忆化数组及递归栈。
// ============================================================================
// clang-format on

class Solution {
    private int k;
    private int[] coins;
    private Integer[][] f;
    private List<Integer>[] g;

    public int maximumPoints(int[][] edges, int[] coins, int k) {
        this.k = k;
        this.coins = coins;
        int n = coins.length;
        f = new Integer[n][15];
        g = new List[n];
        Arrays.setAll(g, i -> new ArrayList<>());
        for (var e : edges) {
            int a = e[0], b = e[1];
            g[a].add(b);
            g[b].add(a);
        }
        return dfs(0, -1, 0);
    }

    private int dfs(int i, int fa, int j) {
        if (f[i][j] != null) {
            return f[i][j];
        }
        // 方案一：当前节点金币右移 j 位后减 k，子节点位移不变
        int a = (coins[i] >> j) - k;
        // 方案二：当前节点金币右移 j+1 位，子节点位移加 1
        int b = coins[i] >> (j + 1);
        for (int c : g[i]) {
            if (c != fa) {
                a += dfs(c, i, j);
                // 右移达到 14 位后所有金币归零，仅在 j < 14 时继续累加子树
                if (j < 14) {
                    b += dfs(c, i, j + 1);
                }
            }
        }
        return f[i][j] = Math.max(a, b);
    }
}
