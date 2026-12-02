// clang-format off
// ============================================================================
// 2522. 将字符串分割成值不超过 K 的子字符串 - 方法一：记忆化搜索
// 【算法思路】
// 定义 dfs(i) 表示将后缀 s[i..n-1] 分割成值不超过 k 的子串所需的最少段数，边界为 dfs(n) = 0。
// 从下标 i 向右扩展终点 j 并累加子串数值 v = v * 10 + (s[j] - '0')，一旦 v > k 立即停止（因为每位都是 1..9，继续扩展只会更大）；对每个合法的 j，用 dfs(j + 1) 更新最小值，最终 dfs(i) = min(dfs(j + 1)) + 1。配合记忆化数组 f[i] 避免重复计算。
// 【图示推演】
// 以 s = 「165462」, k = 60 为例：
//   dfs(0): 可切 「1」(->dfs(1)) 或 「16」(->dfs(2))，取最优 「16」+dfs(2)
//   dfs(2): 可切 「5」(->dfs(3)) 或 「54」(->dfs(4))，取最优 「54」+dfs(4)
//   dfs(4): 「62」>60，只能切 「6」+dfs(5)，dfs(5) 切 「2」+dfs(6)=1
//   回溯汇总：1 + 1 + 1 + 1 = 4 段（「16」, 「54」, 「6」, 「2」）。
// 【复杂度分析】
// 时间复杂度：O(n * log10(k))，每个起点最多向右枚举 log10(k) 位；空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
    private Integer[] f;
    private int n;
    private String s;
    private int k;
    private int inf = 1 << 30;

    public int minimumPartition(String s, int k) {
        n = s.length();
        f = new Integer[n];
        this.s = s;
        this.k = k;
        int ans = dfs(0);
        return ans < inf ? ans : -1;
    }

    private int dfs(int i) {
        if (i >= n) {
            return 0;
        }
        // 若状态 i 已计算过，直接返回记忆化结果
        if (f[i] != null) {
            return f[i];
        }
        int res = inf;
        long v = 0;
        for (int j = i; j < n; ++j) {
            v = v * 10 + (s.charAt(j) - '0');
            // 当前子串数值超过 k，停止向右扩展
            if (v > k) {
                break;
            }
            // 取所有合法分割点后的最少段数
            res = Math.min(res, dfs(j + 1));
        }
        return f[i] = res + 1;
    }
}
