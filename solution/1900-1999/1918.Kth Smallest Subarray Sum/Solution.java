// clang-format off
// ============================================================================
// 1918. 第 K 小的子数组和 - 方法一：二分答案 + 滑动窗口
//
// 【算法思路】
// 由于数组元素均为正整数，子数组和不超过 s 的子数组个数 f(s) 随 s 单调不减，具备二分性质。
// 在区间 [min(nums), sum(nums)] 上二分枚举目标和 mid，寻找最小的 s 使得 f(s) >= k。
// 计算 f(s) 时利用双指针滑动窗口：右指针 i 扩展累加元素，若窗口和 t > s 则右移左指针 j 收缩，此时以 i 结尾的合法子数组共有 i - j + 1 个。
//
// 【图示推演】
// 以 nums = [2, 1, 3], k = 4 为例，初始 l = 1, r = 6：
//   mid = 3：滑动窗口统计和 <= 3 的子数组：[2],[1],[2,1],[3] 共 4 个 >= 4 → r = 3
//   mid = 2：统计和 <= 2 的子数组：[2],[1] 共 2 个 < 4 → l = 3
// 循环结束 l == r == 3，即第 4 小的子数组和为 3。
//
// 【复杂度分析】
// 时间复杂度：O(n log S)，其中 n 为数组长度，S 为数组元素总和，每次二分判定耗时 O(n)。
// 空间复杂度：O(1)，仅使用常数个指针与计数变量。
// ============================================================================
// clang-format on

class Solution {
    public int kthSmallestSubarraySum(int[] nums, int k) {
        int l = 1 << 30, r = 0;
        for (int x : nums) {
            l = Math.min(l, x);
            r += x;
        }
        while (l < r) {
            int mid = (l + r) >> 1;
            // 若和 <= mid 的子数组不少于 k 个，收缩右边界 r = mid
            if (f(nums, mid) >= k) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }

    private int f(int[] nums, int s) {
        int t = 0, j = 0;
        int cnt = 0;
        for (int i = 0; i < nums.length; ++i) {
            t += nums[i];
            // 窗口和大于 s 时，右移左指针 j 收缩窗口
            while (t > s) {
                t -= nums[j++];
            }
            // 以 i 结尾的合法子数组个数为 i - j + 1
            cnt += i - j + 1;
        }
        return cnt;
    }
}