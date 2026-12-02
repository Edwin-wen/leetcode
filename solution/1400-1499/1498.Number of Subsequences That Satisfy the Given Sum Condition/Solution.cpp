// clang-format off
// ============================================================================
// 1498. 满足条件的子序列数目 - 方法一：排序 + 二分查找
// 【算法思路】
// 子序列是否合法仅取决于其最小值与最大值之和，因此排序不改变满足条件的子序列数目。
// 预处理 2 的幂次数组 f。排序后枚举最小值 nums[i]（需满足 2 * nums[i] <= target），二分找到满足 nums[j] <= target - nums[i] 的最大下标 j，区间 (i, j] 中每个元素可选可不选，共贡献 2^(j - i) 个子序列。
// 【图示推演】
// nums = [3, 5, 6, 7], target = 9
// i=0(3): 需 <= 6 -> 最大 j=2(6), 贡献 2^(2-0) = 4 ([3],[3,5],[3,6],[3,5,6])
// i=1(5): 5 * 2 = 10 > 9 -> 提前终止循环
// 总计返回 4
// 【复杂度分析】
// 时间复杂度：O(n log n)，空间复杂度：O(n)，其中 n 为数组长度。
// ============================================================================
// clang-format on

class Solution {
public:
    int numSubseq(vector<int>& nums, int target) {
        sort(nums.begin(), nums.end());
        const int mod = 1e9 + 7;
        int n = nums.size();
        int f[n + 1];
        f[0] = 1;
        for (int i = 1; i <= n; ++i) {
            // 预处理 2^i mod (10^9 + 7)，避免重复快速幂
            f[i] = (f[i - 1] * 2) % mod;
        }
        int ans = 0;
        for (int i = 0; i < n && nums[i] * 2 <= target; ++i) {
            // 二分查找最后一个 <= target - nums[i] 的元素下标 j
            int j = upper_bound(nums.begin() + i + 1, nums.end(), target - nums[i]) - nums.begin() - 1;
            // 累加固定 nums[i] 为最小值时的合法子序列数 2^(j - i)
            ans = (ans + f[j - i]) % mod;
        }
        return ans;
    }
};