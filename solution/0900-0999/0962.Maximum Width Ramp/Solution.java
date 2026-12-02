// clang-format off
// ============================================================================
// 962. 最大宽度坡 - 方法一：单调栈
// 【算法思路】
// 若存在 i1 < i2 且 nums[i1] <= nums[i2]，则 i2 永远不会成为最优坡的左端点（选 i1 既更靠左又更容易满足 <= nums[j]）。因此所有候选左端点必然构成从 0 开始的严格递减序列。
// 先从左到右扫描数组，用单调递减栈 stk 记录所有候选左端点下标；再从右向左枚举右端点 i，只要栈非空且 nums[stk.top()] <= nums[i]，就弹出栈顶并更新最大宽度 i - stk.top()，栈空时提前结束。
// 【图示推演】
// 例：nums = [6, 0, 8, 2, 1, 5]
// 正向建单调递减栈：stk = [0(6), 1(0)]
// 逆向扫描右端点：i=5(5) >= nums[1](0) -> 弹出 1，ans = 5 - 1 = 4
// 继续扫描无更优匹配，最终返回 4。
// 【复杂度分析】
// 时间复杂度：O(n)，每个下标最多入栈和出栈各一次。空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
    public int maxWidthRamp(int[] nums) {
        int n = nums.length;
        Deque<Integer> stk = new ArrayDeque<>();
        for (int i = 0; i < n; ++i) {
            // 构造严格递减的候选左端点单调栈
            if (stk.isEmpty() || nums[stk.peek()] > nums[i]) {
                stk.push(i);
            }
        }
        int ans = 0;
        for (int i = n - 1; i >= 0; --i) {
            // 从右向左枚举右端点，弹出可构成坡的栈顶并更新 ans
            while (!stk.isEmpty() && nums[stk.peek()] <= nums[i]) {
                ans = Math.max(ans, i - stk.pop());
            }
            // 栈空即可提前结束循环
            if (stk.isEmpty()) {
                break;
            }
        }
        return ans;
    }
}