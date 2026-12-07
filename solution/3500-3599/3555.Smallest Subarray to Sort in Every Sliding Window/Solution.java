// clang-format off
// ============================================================================
// 3555. 排序每个滑动窗口中最小的子数组 - 方法一：枚举 + 维护左侧最大值和右侧最小值
// 【算法思路】
// 枚举每个长度为 k 的滑动窗口 [i, i + k - 1]，在窗口内求「最短无序连续子数组」长度。
// 在一次循环中同时双向扫描窗口：从左向右维护前缀最大值 mx，若 nums[k] < mx 说明该位置破坏升序，更新右边界 r = k；从右向左维护后缀最小值 mi，若 nums[p] > mi 说明该位置破坏升序，更新左边界 l = p。
// 若扫描后 r == -1，说明窗口本身已非递减，返回 0；否则返回 r - l + 1。
// 【图示推演】
// 以窗口 [1, 3, 2] (i=0, j=2) 为例：
// 左向右：1(mx=1) -> 3(mx=3) -> 2 < mx(3) 更新 r = 2
// 右向左：2(mi=2) -> 3 > mi(2) 更新 l = 1 -> 1(mi=1)
// 最小需排序子数组为 [1..2] 即 [3, 2]，长度 r - l + 1 = 2
// 【复杂度分析】
// 时间复杂度：O(n * k)，共 n - k + 1 个窗口，每个窗口扫描 O(k)。
// 空间复杂度：O(1)，不计结果数组仅使用常数额外空间。
// ============================================================================
// clang-format on

class Solution {
    private int[] nums;
    private final int inf = 1 << 30;

    public int[] minSubarraySort(int[] nums, int k) {
        this.nums = nums;
        int n = nums.length;
        int[] ans = new int[n - k + 1];
        for (int i = 0; i < n - k + 1; ++i) {
            ans[i] = f(i, i + k - 1);
        }
        return ans;
    }

    private int f(int i, int j) {
        int mi = inf, mx = -inf;
        int l = -1, r = -1;
        for (int k = i; k <= j; ++k) {
            // 从左向右维护前缀最大值 mx，更新无序右边界 r
            if (nums[k] < mx) {
                r = k;
            } else {
                mx = nums[k];
            }
            int p = j - k + i;
            // 从右向左维护后缀最小值 mi，更新无序左边界 l
            if (nums[p] > mi) {
                l = p;
            } else {
                mi = nums[p];
            }
        }
        // r == -1 说明窗口非递减返回 0，否则返回 r - l + 1
        return r == -1 ? 0 : r - l + 1;
    }
}