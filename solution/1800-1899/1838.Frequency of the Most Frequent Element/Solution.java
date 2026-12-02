// clang-format off
// ============================================================================
// 1838. 最高频元素的频数 - 方法一：排序 + 前缀和 + 二分查找
//
// 【算法思路】
// 1. 最优目标值必为原数组中的某个元素，且被递增的元素在排序后必构成一段连续子数组（以目标值为右端点）。
// 2. 频数具有单调性：若频数 m 可行，则所有更小频数均可行。排序后预处理前缀和 s，在 [1, n] 上二分查找最大可行频数。
// 3. 判定 check(m) 时，枚举每个长度为 m 的窗口 [i-m, i-1]，将窗口内元素全变为 nums[i-1] 所需操作数为 nums[i-1]*m - (s[i]-s[i-m])，判断是否 <= k。
//
// 【图示推演】
// 以 nums = [1, 2, 4], k = 5 为例（已排序，前缀和 s = [0, 1, 3, 7]）：
//   二分 l=1, r=3 -> mid=2：窗口 [1,2] 需 2*2-(3-0)=1 <= 5，可行 -> l=2
//   二分 l=2, r=3 -> mid=3：窗口 [1,2,4] 需 4*3-(7-0)=5 <= 5，可行 -> l=3
//   l == r == 3，返回 3
//
// 【复杂度分析】
// - 时间复杂度：O(n log n)，排序与二分查找（每次 check 为 O(n)）均为 O(n log n)。
// - 空间复杂度：O(n)，前缀和数组占用 O(n) 空间。
// ============================================================================
// clang-format on

class Solution {
    private int[] nums;
    private long[] s;
    private int k;

    public int maxFrequency(int[] nums, int k) {
        this.k = k;
        this.nums = nums;
        // 升序排序
        Arrays.sort(nums);
        int n = nums.length;
        s = new long[n + 1];
        for (int i = 1; i <= n; ++i) {
            // 预处理前缀和数组
            s[i] = s[i - 1] + nums[i - 1];
        }
        int l = 1, r = n;
        while (l < r) {
            // 向上取整二分查找最大可行频数
            int mid = (l + r + 1) >> 1;
            if (check(mid)) {
                l = mid;
            } else {
                r = mid - 1;
            }
        }
        return l;
    }

    private boolean check(int m) {
        for (int i = m; i <= nums.length; ++i) {
            // 计算长为 m 的窗口全变为 nums[i-1] 所需操作数
            if (1L * nums[i - 1] * m - (s[i] - s[i - m]) <= k) {
                return true;
            }
        }
        return false;
    }
}