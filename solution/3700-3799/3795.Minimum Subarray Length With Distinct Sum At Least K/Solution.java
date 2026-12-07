// clang-format off
// ============================================================================
// 3795. 不同元素和至少为 K 的最短子数组长度 - 方法一：滑动窗口
// 【算法思路】
// 由于数组元素均为正整数，子数组中不同元素之和随窗口右扩单调不减、随左缩单调不增，满足滑动窗口的单调性条件。
// 用哈希表 cnt 统计窗口 [l, r] 内各元素的频次，变量 s 维护窗口内不同元素的和：右移 r 时仅当 cnt[nums[r]] 从 0 变为 1 才将 nums[r] 加入 s。
// 一旦 s >= k，不断更新最短长度 ans = min(ans, r - l + 1) 并右移左指针 l，仅当 cnt[nums[l]] 减为 0 时从 s 中减去 nums[l]。
// 【图示推演】
// 以 nums = [2, 2, 3, 1], k = 4 为例：
// r=0(2): cnt={2:1}, s=2 < 4
// r=1(2): cnt={2:2}, s=2 < 4（重复不加）
// r=2(3): cnt={2:2,3:1}, s=5 >= 4 -> ans=3；缩左 l=0(2): cnt={2:1,3:1}, s=5 >= 4 -> ans=2
// 继续缩左 l=1(2): cnt={3:1}, s=3 < 4；r=3(1): s=4 >= 4 -> ans=min(2,2)=2 -> 返回 2
// 【复杂度分析】
// 时间复杂度：O(n)，左右指针各最多移动 n 次，其中 n 为数组长度。
// 空间复杂度：O(n)，哈希表最多存储窗口内 n 个不同元素。
// ============================================================================
// clang-format on

class Solution {
    public int minLength(int[] nums, int k) {
        int n = nums.length;
        int ans = n + 1;
        Map<Integer, Integer> cnt = new HashMap<>();
        int l = 0;
        long s = 0;
        for (int r = 0; r < n; ++r) {
            // 元素在窗口中频次由 0 变 1 时，计入不同元素和 s
            if (cnt.merge(nums[r], 1, Integer::sum) == 1) {
                s += nums[r];
            }
            // 当前窗口合法，更新最短长度并持续右移左边界
            while (s >= k) {
                ans = Math.min(ans, r - l + 1);
                // 元素频次降为 0 时从不同元素和中移除
                if (cnt.merge(nums[l], -1, Integer::sum) == 0) {
                    s -= nums[l];
                }
                ++l;
            }
        }
        return ans > n ? -1 : ans;
    }
}
