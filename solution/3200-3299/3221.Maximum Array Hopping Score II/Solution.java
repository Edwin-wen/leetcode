// clang-format off
// ============================================================================
// 3221. 最大数组跳跃得分 II - 方法一：单调栈
// 【算法思路】
// 从下标 i 跳到 j 的得分为 (j - i) * nums[j]，相当于区间 (i, j] 的每一步都以 nums[j] 计费。
// 要使总得分最大，每个位置都应尽量被其右侧更大的元素覆盖：用单调递减栈维护下标，遇到 nums[i] >= nums[stk.top] 时弹出栈顶，最终栈中保留的正是从左到右的最优落脚点序列（后缀严格递减最大值链）。
// 最后从起点 0 依次跳向栈中各下标 j，累加 (j - i) * nums[j] 即可。
// 【图示推演】
// 以 nums = [4, 5, 2, 8, 9, 1, 3] 为例：
// 单调递减栈扫描后保留下标 stk = [4, 6]（对应值 [9, 3]）
// 跳跃 0 -> 4: (4 - 0) * 9 = 36
// 跳跃 4 -> 6: (6 - 4) * 3 = 6，总得分 36 + 6 = 42。
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为数组 nums 的长度。
// ============================================================================
// clang-format on

class Solution {
    public long maxScore(int[] nums) {
        Deque<Integer> stk = new ArrayDeque<>();
        for (int i = 0; i < nums.length; ++i) {
            // 维护栈中对应元素严格递减，弹出不大于 nums[i] 的下标
            while (!stk.isEmpty() && nums[stk.peek()] <= nums[i]) {
                stk.pop();
            }
            stk.push(i);
        }
        long ans = 0, i = 0;
        while (!stk.isEmpty()) {
            // 从栈底（队尾）依次取出最优跳跃目标下标 j
            int j = stk.pollLast();
            // 累加跳跃得分 (j - i) * nums[j]
            ans += (j - i) * nums[j];
            i = j;
        }
        return ans;
    }
}