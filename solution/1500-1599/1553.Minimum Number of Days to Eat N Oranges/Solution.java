// clang-format off
// ============================================================================
// 1553. 吃掉 N 个橘子的最少天数 - 方法一：记忆化搜索
// 【算法思路】
// 1. 若剩余 n < 2，直接返回 n；否则最优策略必为先逐个吃掉余数，使 n 成为 2 或 3 的倍数后再整除。
// 2. 状态转移：dfs(n) = 1 + min(n % 2 + dfs(n // 2), n % 3 + dfs(n // 3))。
// 3. 使用哈希表记忆化已计算的状态，由于每次都除以 2 或 3，可达状态数为 O(log^2 n)。
// 【图示推演】
// 以 n = 10 为例：
//   dfs(10) = 1 + min(0 + dfs(5), 1 + dfs(3))
//   dfs(3)  = 1 + min(1 + dfs(1), 0 + dfs(1)) = 1 + 1 = 2
//   dfs(5)  = 1 + min(1 + dfs(2), 2 + dfs(1)) = 1 + 3 = 4
//   故 dfs(10) = 1 + min(4, 1 + 2) = 4
// 【复杂度分析】
// 时间复杂度：O(log^2 n)，空间复杂度：O(log^2 n)。
// ============================================================================
// clang-format on

class Solution {
    private Map<Integer, Integer> f = new HashMap<>();

    public int minDays(int n) {
        return dfs(n);
    }

    private int dfs(int n) {
        // 递归边界：n < 2 时直接返回 n
        if (n < 2) {
            return n;
        }
        // 命中记忆化表直接返回
        if (f.containsKey(n)) {
            return f.get(n);
        }
        // 在「余数 + 除 2」与「余数 + 除 3」两条路径中取最小值
        int res = 1 + Math.min(n % 2 + dfs(n / 2), n % 3 + dfs(n / 3));
        f.put(n, res);
        return res;
    }
}