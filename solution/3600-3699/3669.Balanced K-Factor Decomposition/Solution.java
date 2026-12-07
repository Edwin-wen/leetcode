// clang-format off
// ============================================================================
// 3669. K 因数分解 - 方法一：预处理因数 + DFS
// 【算法思路】
// 由于 n <= 10^5 且 k <= 5，先用倍数法预处理 1..10^5 内每个数的所有正因数列表 g[x]。
// 设计递归函数 dfs(i, x, mi, mx) 表示当前还需再拆出 i + 1 个因数（已放入 path 的最小值为 mi、最大值为 mx）、剩余乘积为 x：当 i == 0 时将最后的 x 放入 path[0] 并用 max(mx, x) - min(mi, x) 更新最小极差与最优方案；否则枚举 x 的每个因数 y 写入 path[i] 并递归 dfs(i - 1, x / y, min(mi, y), max(mx, y))。
// 【图示推演】
// 示例 n = 44, k = 3：
//   g[44] = [1, 2, 4, 11, 22, 44]
//   分支 y=2 -> x=22 -> 分支 y=2 -> 剩余 x=11 -> 方案 [11, 2, 2], 极差 11-2 = 9
//   遍历所有因数组合后保留极差最小的方案 [2, 2, 11]
// 【复杂度分析】
// 时间复杂度：O(M log M + d(n)^(k-1))，其中 M = 10^5 为预处理上界、d(n) 为 n 的因数个数；空间复杂度：O(M log M)。
// ============================================================================
// clang-format on

class Solution {
    static final int MX = 100_001;
    static List<Integer>[] g = new ArrayList[MX];

    static {
        for (int i = 0; i < MX; i++) {
            g[i] = new ArrayList<>();
        }
        for (int i = 1; i < MX; i++) {
            for (int j = i; j < MX; j += i) {
                // 倍数法预处理 10^5 以内每个数的所有正因数列表
                g[j].add(i);
            }
        }
    }

    private int cur;
    private int[] ans;
    private int[] path;

    public int[] minDifference(int n, int k) {
        cur = Integer.MAX_VALUE;
        ans = null;
        path = new int[k];
        dfs(k - 1, n, Integer.MAX_VALUE, 0);
        return ans;
    }

    private void dfs(int i, int x, int mi, int mx) {
        if (i == 0) {
            // 到达最后一个因数，计算当前分解方案的极差并更新最优解
            int d = Math.max(mx, x) - Math.min(mi, x);
            if (d < cur) {
                cur = d;
                path[i] = x;
                ans = path.clone();
            }
            return;
        }
        for (int y : g[x]) {
            path[i] = y;
            // 枚举剩余值 x 的正因数 y，更新最值并递归分解 x / y
            dfs(i - 1, x / y, Math.min(mi, y), Math.max(mx, y));
        }
    }
}
