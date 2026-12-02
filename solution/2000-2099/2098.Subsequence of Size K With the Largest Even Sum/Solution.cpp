// clang-format off
// ============================================================================
// 2098. 长度为 K 的最大偶数和子序列 - 方法一：贪心 + 排序
//
// 【算法思路】
// 1. 子序列不要求连续，先将数组升序排序，贪心选取最大的 k 个数求和记为 ans。若 ans 已为偶数，则必然是全局最大偶数和，直接返回。
// 2. 若 ans 为奇数，必须将已选的 k 个数中的一个替换为未选的 n - k 个数中奇偶性不同的一个，且要使总和损失最小。仅有两种最优替换方案：
//    - 用未选中的最大奇数 mx1 替换已选中的最小偶数 mi1；
//    - 用未选中的最大偶数 mx2 替换已选中的最小奇数 mi2。
// 3. 取两种方案的较大值；若两种替换均不可行（结果仍小于 0），返回 -1。
//
// 【图示推演】
// nums = [4, 1, 5, 3, 1], k = 3
// 排序后: [1, 1, | 3, 4, 5]   (未选: [1, 1], 已选最大3个: [3, 4, 5])
//   初始 ans = 3 + 4 + 5 = 12 (偶数 -> 直接返回 12)
// 若最大 k 个和为奇数，则在 ans - mi1 + mx1 与 ans - mi2 + mx2 中取大者。
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序耗时，后续扫描为 O(n)。
// 空间复杂度：O(log n)，排序所需的栈空间。
// ============================================================================
// clang-format on

class Solution {
public:
    long long largestEvenSum(vector<int>& nums, int k) {
        sort(nums.begin(), nums.end());
        long long ans = 0;
        int n = nums.size();
        for (int i = 0; i < k; ++i) {
            // 贪心累加最大的 k 个元素，若和已是偶数直接返回
            ans += nums[n - i - 1];
        }
        if (ans % 2 == 0) {
            return ans;
        }
        const int inf = 1 << 29;
        int mx1 = -inf, mx2 = -inf;
        // 在未选区 [0, n-k) 中找最大奇数 mx1 与最大偶数 mx2
        for (int i = 0; i < n - k; ++i) {
            if (nums[i] % 2) {
                mx1 = nums[i];
            } else {
                mx2 = nums[i];
            }
        }
        int mi1 = inf, mi2 = inf;
        // 在已选区 [n-k, n) 中找最小偶数 mi1 与最小奇数 mi2
        for (int i = n - 1; i >= n - k; --i) {
            if (nums[i] % 2) {
                mi2 = nums[i];
            } else {
                mi1 = nums[i];
            }
        }
        // 比较两种奇偶互换方案，取最大合法偶数和
        ans = max(ans - mi1 + mx1, ans - mi2 + mx2);
        return ans < 0 ? -1 : ans;
    }
};