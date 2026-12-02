// clang-format off
// ============================================================================
// 2025. 分割数组的最多方案数 - 方法一：前缀和 + 左右哈希表动态维护
//
// 【算法思路】
// 预处理前缀和数组 s（s[i] = sum(nums[0..i])），总和为 s[n - 1]。合法分割点 pivot 对应前缀和 s[0..n-2] 中恰等于总和一半的个数。
// 不修改任何元素时，若总和 s[n - 1] 为偶数，方案数为 right[s[n - 1] / 2]。
// 枚举将 nums[i] 修改为 k，总和增量 d = k - nums[i]：i 左侧的分割点前缀和不变（需满足原前缀和 == (s[n-1] + d) / 2），i 及右侧的分割点前缀和均增加 d（需满足原前缀和 == (s[n-1] - d) / 2）。用 left 与 right 两个哈希表动态维护左右两侧的前缀和计数即可 O(n) 求解。
//
// 【图示推演】
// 以 nums = [2, -1, 2], k = 3 为例，前缀和 s = [2, 1, 3]，初始 right = {2:1, 1:1}, left = {}：
//   不修改：总和 3 为奇数 -> ans = 0
//   i=0(改2->3, d=1): 新总和 4，查 left[2]+right[1] = 0+1 = 1 -> ans = 1
//   移动 s[0]=2 从 right 到 left，继续枚举 i=1, 2  ==> 最终 ans = 1
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为数组 nums 的长度。
// 空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
public:
    int waysToPartition(vector<int>& nums, int k) {
        int n = nums.size();
        long long s[n];
        s[0] = nums[0];
        unordered_map<long long, int> right;
        for (int i = 0; i < n - 1; ++i) {
            // 预处理前缀和，并把所有合法分割点 [0..n-2] 的前缀和计入 right
            right[s[i]]++;
            s[i + 1] = s[i] + nums[i + 1];
        }
        int ans = 0;
        if (s[n - 1] % 2 == 0) {
            // 不修改元素时，总和为偶数则统计等于总和一半的分割点数
            ans = right[s[n - 1] / 2];
        }
        unordered_map<long long, int> left;
        for (int i = 0; i < n; ++i) {
            int d = k - nums[i];
            if ((s[n - 1] + d) % 2 == 0) {
                // 修改 nums[i] 后，分别在 left 与 right 中查询满足新平衡条件的前缀和计数
                int t = left[(s[n - 1] + d) / 2] + right[(s[n - 1] - d) / 2];
                ans = max(ans, t);
            }
            left[s[i]]++;
            right[s[i]]--;
        }
        return ans;
    }
};