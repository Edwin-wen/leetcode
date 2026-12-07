// clang-format off
// ============================================================================
// 3098. 求出所有子序列的能量和 - 方法一：记忆化搜索
//
// 【算法思路】
// 1. 子序列的能量是其中任意两数之差绝对值的最小值；先将 nums 升序排序，则任意子序列的最小差值必出现在相邻被选元素之间。
// 2. 定义 dfs(i, j, k, mi) 表示当前考虑到下标 i、上一个选中下标为 j（j = n 表示尚未选过）、还需选 k 个元素、当前最小差值为 mi 时的能量和。
// 3. 对位置 i 分别尝试「不选」与「选（更新 mi = min(mi, nums[i] - nums[j])）」两条分支，剩余元素不足 k 时直接剪枝返回 0，并用哈希表按四元组状态记忆化。
//
// 【图示推演】
// 以 nums = [1, 2, 3, 4], k = 3 为例（已排序）：
// 长度为 3 的子序列及相邻最小差：
// [1, 2, 3] -> min(1, 1) = 1；[1, 2, 4] -> min(1, 2) = 1
// [1, 3, 4] -> min(2, 1) = 1；[2, 3, 4] -> min(1, 1) = 1
// 能量总和 = 1 + 1 + 1 + 1 = 4。
//
// 【复杂度分析】
// 时间复杂度：O(n^4 * k)，其中 n 为数组长度，mi 至多有 O(n^2) 种不同差值。
// 空间复杂度：O(n^4 * k)，用于记忆化存储搜索状态。
// ============================================================================
// clang-format on

class Solution {
public:
    int sumOfPowers(vector<int>& nums, int k) {
        unordered_map<long long, int> f;
        const int mod = 1e9 + 7;
        int n = nums.size();
        // 升序排序后，子序列的最小绝对差只可能出现在相邻选中元素之间
        sort(nums.begin(), nums.end());
        auto dfs = [&](this auto&& dfs, int i, int j, int k, int mi) -> int {
            if (i >= n) {
                return k == 0 ? mi : 0;
            }
            if (n - i < k) {
                return 0;
            }
            // 将状态四元组 (mi, i, j, k) 位压缩编码为 64 位整数作为哈希键
            long long key = (1LL * mi) << 18 | (i << 12) | (j << 6) | k;
            if (f.contains(key)) {
                return f[key];
            }
            long long ans = dfs(i + 1, j, k, mi);
            if (j == n) {
                ans += dfs(i + 1, i, k - 1, mi);
            } else {
                // 选入 nums[i] 时用 nums[i] - nums[j] 更新当前最小差值 mi
                ans += dfs(i + 1, i, k - 1, min(mi, nums[i] - nums[j]));
            }
            ans %= mod;
            f[key] = ans;
            return f[key];
        };
        return dfs(0, n, k, INT_MAX);
    }
};
