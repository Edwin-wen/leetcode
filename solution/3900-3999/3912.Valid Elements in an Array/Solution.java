// clang-format off
// ============================================================================
// 3912. 数组中的有效元素 - 方法一：预处理数组
// 【算法思路】
// 元素 nums[i] 有效当且仅当它严格大于左侧最大值，或位于数组末位，或严格大于右侧最大值。
// 先从右向左预处理后缀最大值数组 right，再从左向右遍历并同步维护前缀最大值 left，满足 x > left || i == n - 1 || x > right[i + 1] 时加入答案。
// 【图示推演】
// 以 nums = [1, 2, 4, 2, 3, 2] 为例：
// 后缀最大 right = [4, 4, 4, 3, 3, 2]
// i=0(1): 1 > left(0) -> 有效, left=1
// i=1(2): 2 > left(1) -> 有效, left=2
// i=2(4): 4 > left(2) -> 有效, left=4
// i=3(2): 2<=4 且 2<=right[4](3) -> 无效
// i=4(3): 3 > right[5](2) -> 有效; i=5(2): 末位 -> 有效
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为数组长度，前后各遍历一次。
// 空间复杂度：O(n)，用于存储后缀最大值数组 right。
// ============================================================================
// clang-format on

class Solution {
    public List<Integer> findValidElements(int[] nums) {
        int n = nums.length;
        int[] right = new int[n];
        right[n - 1] = nums[n - 1];
        // 从右向左预处理后缀最大值 right[i] = max(nums[i..n-1])
        for (int i = n - 2; i >= 0; i--) {
            right[i] = Math.max(right[i + 1], nums[i]);
        }
        int left = 0;
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            int x = nums[i];
            // 严格大于左侧最大、位于末位或严格大于右侧最大即为有效元素
            if (x > left || i == n - 1 || x > right[i + 1]) {
                ans.add(x);
            }
            // 更新左侧前缀最大值 left
            left = Math.max(left, x);
        }
        return ans;
    }
}
