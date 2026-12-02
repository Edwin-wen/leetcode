// clang-format off
// ============================================================================
// 2247. K 条高速公路的最大旅行费用 - 方法一：状态压缩动态规划
// 【算法思路】
// 由于每个城市最多访问一次，n 个城市最多只能走 n - 1 条边，因此若 k >= n 直接返回 -1。
// 城市数 n <= 15，可用长度为 n 的二进制掩码 i 表示已访问城市集合，定义 f[i][j] 为已访问集合为 i 且当前停在城市 j 时的最大旅行费用。
// 初始单点状态 f[1 << j][j] = 0，其余为 -inf；枚举状态 i 与终点 j，从邻居 h（满足 h 在 i 中）转移：f[i][j] = max(f[i][j], f[i ^ (1 << j)][h] + cost)；当 popcount(i) == k + 1 时更新答案。
// 【图示推演】
// 状态转移示意（集合 i 包含城市 j 和邻居 h）：
//   前置状态：集合 i ^ (1 << j)，停在城市 h，费用 f[i ^ (1 << j)][h]
//     -- 经过公路 (h, j) 费用 cost -->
//   当前状态：集合 i，停在城市 j，更新 f[i][j]
//   若 popcount(i) == k + 1（恰经过 k 条公路），更新 ans = max(ans, f[i][j])。
// 【复杂度分析】
// 时间复杂度：O(2^n * (n + m))，其中 n 为城市数，m 为公路数。
// 空间复杂度：O(2^n * n)，用于存储状压 DP 状态表 f。
// ============================================================================
// clang-format on

class Solution {
    public int maximumCost(int n, int[][] highways, int k) {
        // n 个城市不重复访问最多经过 n - 1 条公路
        if (k >= n) {
            return -1;
        }
        List<int[]>[] g = new List[n];
        Arrays.setAll(g, h -> new ArrayList<>());
        for (int[] h : highways) {
            int a = h[0], b = h[1], cost = h[2];
            g[a].add(new int[] {b, cost});
            g[b].add(new int[] {a, cost});
        }
        int[][] f = new int[1 << n][n];
        for (int[] e : f) {
            Arrays.fill(e, -(1 << 30));
        }
        for (int i = 0; i < n; ++i) {
            // 初始化：从任意单个城市出发时费用为 0
            f[1 << i][i] = 0;
        }
        int ans = -1;
        for (int i = 0; i < 1 << n; ++i) {
            for (int j = 0; j < n; ++j) {
                if ((i >> j & 1) == 1) {
                    for (var e : g[j]) {
                        int h = e[0], cost = e[1];
                        if ((i >> h & 1) == 1) {
                            // 从去掉 j 的集合中经邻居 h 转移到 j，累加公路费用
                            f[i][j] = Math.max(f[i][j], f[i ^ (1 << j)][h] + cost);
                        }
                    }
                }
                // 访问城市数恰好为 k + 1（经过 k 条公路）时更新答案
                if (Integer.bitCount(i) == k + 1) {
                    ans = Math.max(ans, f[i][j]);
                }
            }
        }
        return ans;
    }
}