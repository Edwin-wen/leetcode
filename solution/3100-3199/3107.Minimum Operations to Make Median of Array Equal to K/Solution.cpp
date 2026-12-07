// clang-format off
// ============================================================================
// 3107. 使数组中位数等于 K 的最少操作数 - 方法一：贪心 + 排序
//
// 【算法思路】
// 1. 将数组 nums 升序排序，中位数所在下标为 m = n >> 1（长度为偶数时取中间两个数的较大者，恰好对应 n/2）。
// 2. 首先必须将 nums[m] 调整为 k，产生基础代价 |nums[m] - k|。
// 3. 若 nums[m] > k，则 m 右侧所有数均 >= nums[m] > k 已满足要求，只需将 m 左侧所有 > k 的数压低至 k；若 nums[m] <= k，则 m 左侧均 <= k 已满足要求，只需将 m 右侧所有 < k 的数抬高至 k。
//
// 【图示推演】
// 以 nums = [2, 5, 6, 8, 5], k = 4 为例，排序得 [2, 5, 5, 6, 8]，m = 2：
// nums[2] = 5 > 4：先将 nums[2] 减至 4（代价 1）
// 向左扫描：nums[1] = 5 > 4，减至 4（代价 +1）；nums[0] = 2 <= 4 停止
// 总最少操作次数为 1 + 1 = 2。
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为数组 nums 的长度，瓶颈在排序。
// 空间复杂度：O(log n)，为排序所需的栈空间。
// ============================================================================
// clang-format on

class Solution {
public:
    long long minOperationsToMakeMedianK(vector<int>& nums, int k) {
        // 升序排序后定位中位数下标 m = n / 2
        sort(nums.begin(), nums.end());
        int n = nums.size();
        int m = n >> 1;
        long long ans = abs(nums[m] - k);
        if (nums[m] > k) {
            // 中位数大于 k 时，将左侧所有大于 k 的元素压低至 k
            for (int i = m - 1; i >= 0 && nums[i] > k; --i) {
                ans += nums[i] - k;
            }
        } else {
            // 中位数小于等于 k 时，将右侧所有小于 k 的元素抬高至 k
            for (int i = m + 1; i < n && nums[i] < k; ++i) {
                ans += k - nums[i];
            }
        }
        return ans;
    }
};