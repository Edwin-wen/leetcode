// clang-format off
// ============================================================================
// 1712. 将数组分成三个子数组的方案数 - 方法一：前缀和 + 二分查找
// 【算法思路】
// 预处理非负数组 nums 的单调递增前缀和 s（s[i] 为前 i+1 项和）。枚举第一段 left 的右端点 i（0 <= i < n - 2）。
// 设第二段 mid 的右端点为 p（i < p < n - 1），合法条件为 s[i] <= s[p] - s[i] <= s[n-1] - s[p]，即 2*s[i] <= s[p] <= (s[n-1] + s[i]) / 2；在单调前缀和上两次二分求出合法区间 [j, k)，累加 k - j。
// 【图示推演】
// 以 nums = [1, 2, 2, 2, 5, 0] 为例，s = [1, 3, 5, 7, 12, 12]：
// i = 0 (s[0]=1): 需 2 <= s[p] <= 6 -> p in [1, 2] -> 2 种
// i = 1 (s[1]=3): 需 6 <= s[p] <= 7 -> p in [3, 3] -> 1 种
// i >= 2: 2*s[i] > (12+s[i])/2 -> 0 种；总方案数 = 3
// 【复杂度分析】
// 时间复杂度：O(n log n)；空间复杂度：O(n)，其中 n 为数组长度。
// ============================================================================
// clang-format on

class Solution {
public:
    const int mod = 1e9 + 7;

    int waysToSplit(vector<int>& nums) {
        int n = nums.size();
        vector<int> s(n, nums[0]);
        // 构造单调非递减前缀和数组 s
        for (int i = 1; i < n; ++i) s[i] = s[i - 1] + nums[i];
        int ans = 0;
        for (int i = 0; i < n - 2; ++i) {
            // 二分查找满足 s[j] >= 2*s[i] 的最小中段右端点 j
            int j = lower_bound(s.begin() + i + 1, s.begin() + n - 1, s[i] << 1) - s.begin();
            // 二分查找满足 s[k] > (s[n-1]+s[i])/2 的首个非法位置 k
            int k = upper_bound(s.begin() + j, s.begin() + n - 1, (s[n - 1] + s[i]) >> 1) - s.begin();
            ans = (ans + k - j) % mod;
        }
        return ans;
    }
};