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
public:
    int longestSquareStreak(vector<int>& nums) {
        unordered_set<long long> s(nums.begin(), nums.end());
        int ans = 0;
        unordered_map<long long, int> f;
        auto dfs = [&](this auto&& dfs, long long x) -> int {
            // 递归边界：x 不在集合中，方波长度为 0
            if (!s.contains(x)) {
                return 0;
            }
            // 命中记忆化缓存直接返回
            if (f.contains(x)) {
                return f[x];
            }
            // 状态转移：以 x 为起点的方波长度为 1 + dfs(x^2)
            f[x] = 1 + dfs(x * x);
            return f[x];
        };
        for (long long x : s) {
            ans = max(ans, dfs(x));
        }
        return ans < 2 ? -1 : ans;
    }
};