// clang-format off
// ============================================================================
// 2501. 数组中最长的方波 - 方法二：记忆化搜索
// 【算法思路】
// 先将数组元素存入哈希集合 s，定义 dfs(x) 表示以 x 为首元素的最长方波长度：若 x 不在 s 中返回 0，否则返回 1 + dfs(x * x)。
// 使用哈希表 f 缓存已计算过的 dfs(x)，避免共享后缀的链重复计算，使每个不同元素仅计算一次。
// 取所有起点 dfs(x) 的最大值，若小于 2 则返回 -1。
// 【图示推演】
// 示例: s = {2, 3, 4, 6, 8, 16}
// dfs(16) = 1 + dfs(256) = 1
// dfs(4)  = 1 + dfs(16)  = 2 (复用缓存)
// dfs(2)  = 1 + dfs(4)   = 3 (复用缓存)
// 最大值为 3 >= 2，返回 3。
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为数组长度，每个元素最多递归计算一次。
// 空间复杂度：O(n)，哈希集合与记忆化缓存表共占用 O(n) 空间。
// ============================================================================
// clang-format on

class Solution {
    private Map<Long, Integer> f = new HashMap<>();
    private Set<Long> s = new HashSet<>();

    public int longestSquareStreak(int[] nums) {
        for (long x : nums) {
            s.add(x);
        }
        int ans = 0;
        for (long x : s) {
            ans = Math.max(ans, dfs(x));
        }
        return ans < 2 ? -1 : ans;
    }

    private int dfs(long x) {
        // 元素不存在于集合时返回 0
        if (!s.contains(x)) {
            return 0;
        }
        // 命中记忆化哈希表直接返回
        if (f.containsKey(x)) {
            return f.get(x);
        }
        // 计算 1 + dfs(x^2) 并写入缓存
        int ans = 1 + dfs(x * x);
        f.put(x, ans);
        return ans;
    }
}