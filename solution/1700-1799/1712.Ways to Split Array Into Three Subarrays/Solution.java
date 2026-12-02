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
    private static final int MOD = (int) 1e9 + 7;

    public int waysToSplit(int[] nums) {
        int n = nums.length;
        int[] s = new int[n];
        s[0] = nums[0];
        for (int i = 1; i < n; ++i) {
            s[i] = s[i - 1] + nums[i];
        }
        int ans = 0;
        for (int i = 0; i < n - 2; ++i) {
            // 二分查找满足 s[j] >= 2*s[i] 的左边界 j
            int j = search(s, s[i] << 1, i + 1, n - 1);
            // 二分查找满足 s[k] > (s[n-1]+s[i])/2 的右边界 k
            int k = search(s, ((s[n - 1] + s[i]) >> 1) + 1, j, n - 1);
            // 累加合法分割点个数 k - j 并取模
            ans = (ans + k - j) % MOD;
        }
        return ans;
    }

    private int search(int[] s, int x, int left, int right) {
        while (left < right) {
            int mid = (left + right) >> 1;
            if (s[mid] >= x) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }
}