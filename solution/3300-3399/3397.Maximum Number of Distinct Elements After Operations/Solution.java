// clang-format off
// ============================================================================
// 3397. 执行操作后不同元素的最大数量 - 方法一：排序 + 贪心
// 【算法思路】
// 每个元素 x 可调整为区间 [x - k, x + k] 内的任意整数。将数组升序排序后，区间左、右端点均单调递增，因此可以从左到右贪心地为每个元素分配尽可能小且未被占用的整数，给后续元素留出最大空间。
// 维护上一个成功分配的值 pre（初始为负无穷）：对当前元素 x，尝试分配 cur = min(x + k, max(x - k, pre + 1))；若 cur > pre 则说明区间内仍有可用整数，计数加一并更新 pre = cur。
// 【图示推演】
// 示例 2: nums = [4, 4, 4, 4], k = 1, 排序后各区间均为 [3, 5]
// x=4: cur = min(5, max(3, -inf+1)) = 3 > pre -> ans=1, pre=3
// x=4: cur = min(5, max(3, 4)) = 4 > 3 -> ans=2, pre=4
// x=4: cur = min(5, max(3, 5)) = 5 > 4 -> ans=3, pre=5
// x=4: cur = min(5, max(3, 6)) = 5 == pre (无空位) -> 返回 3
// 【复杂度分析】
// 时间复杂度：O(n log n)，主要开销为排序。空间复杂度：O(log n)（排序栈空间）。
// ============================================================================
// clang-format on

class Solution {
    public int maxDistinctElements(int[] nums, int k) {
        // 升序排序，便于从左到右贪心占最小空位
        Arrays.sort(nums);
        int n = nums.length;
        int ans = 0, pre = Integer.MIN_VALUE;
        for (int x : nums) {
            // 计算区间 [x-k, x+k] 内大于 pre 的最小可用值
            int cur = Math.min(x + k, Math.max(x - k, pre + 1));
            if (cur > pre) {
                ++ans;
                pre = cur;
            }
        }
        return ans;
    }
}
