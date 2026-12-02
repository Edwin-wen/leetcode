// clang-format off
// ============================================================================
// 910. 最小差值 II - 方法一：贪心 + 枚举
//
// 【算法思路】
// 1. 将数组升序排序。若所有元素同加 k 或同减 k，极差不变，为 nums[n-1] - nums[0]。
// 2. 否则最优方案必存在某个分界点 i，使得前缀 nums[0..i-1] 全部 +k，后缀 nums[i..n-1] 全部 -k（不会出现小数减 k 而大数加 k 的更劣情况）。
// 3. 枚举分界点 i ∈ [1, n-1]，变换后最小值为 min(nums[0] + k, nums[i] - k)，最大值为 max(nums[i-1] + k, nums[n-1] - k)，取所有极差的最小值。
//
// 【图示推演】
// 以 nums = [1, 3, 6], k = 3 为例（已排序，初始 ans = 6 - 1 = 5）：
//   i=1 ([1]+3, [3,6]-3 -> [4, 0, 3]): mi=min(4,0)=0, mx=max(4,3)=4 -> 极差 4
//   i=2 ([1,3]+3, [6]-3 -> [4, 6, 3]): mi=min(4,3)=3, mx=max(6,3)=6 -> 极差 3
//   最终最小分数为 3。
//
// 【复杂度分析】
// - 时间复杂度：O(n log n)，排序耗时 O(n log n)，枚举分界点耗时 O(n)。
// - 空间复杂度：O(log n)，排序所需的递归栈空间。
// ============================================================================
// clang-format on

class Solution {
public:
    int smallestRangeII(vector<int>& nums, int k) {
        sort(nums.begin(), nums.end());
        int n = nums.size();
        // 全体同加或同减 k 时极差不变，作为初始答案
        int ans = nums[n - 1] - nums[0];
        for (int i = 1; i < n; ++i) {
            // 枚举分界点 i：前缀 +k、后缀 -k，计算新极差并更新最小值
            int mi = min(nums[0] + k, nums[i] - k);
            int mx = max(nums[i - 1] + k, nums[n - 1] - k);
            ans = min(ans, mx - mi);
        }
        return ans;
    }
};