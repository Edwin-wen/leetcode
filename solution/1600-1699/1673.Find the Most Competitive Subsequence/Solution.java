// clang-format off
// ============================================================================
// 1673. 找出最具竞争力的子序列 - 方法一：单调栈
//
// 【算法思路】
// 最具竞争力的长度为 k 的子序列即字典序最小的长度为 k 的子序列。
// 从左到右遍历 nums，维护单调递增栈 stk：当栈非空、栈顶大于当前元素 nums[i]、
// 且弹出栈顶后剩余元素仍足够凑满 k 个（stk.size() + n - i > k）时，持续弹出栈顶。
// 若栈内元素少于 k 个，则将 nums[i] 入栈；遍历结束后栈中元素即为答案。
//
// 【图示推演】
// 示例：nums = [3, 5, 2, 6], k = 2, n = 4
//   i=0(3): stk = [3]
//   i=1(5): 5>=3, len<2 -> stk = [3, 5]
//   i=2(2): 2<5 且 2+2>2 弹 5；2<3 且 1+2>2 弹 3 -> stk = [2]
//   i=3(6): 6>=2, len<2 -> stk = [2, 6]，返回 [2, 6]
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个元素最多入栈、出栈各一次。
// 空间复杂度：O(k)，栈中最多存储 k 个元素。
// ============================================================================
// clang-format on

class Solution {
    public int[] mostCompetitive(int[] nums, int k) {
        Deque<Integer> stk = new ArrayDeque<>();
        int n = nums.length;
        for (int i = 0; i < nums.length; ++i) {
            // 栈顶大于当前值且剩余元素足够凑满 k 个时出栈
            while (!stk.isEmpty() && stk.peek() > nums[i] && stk.size() + n - i > k) {
                stk.pop();
            }
            // 栈中元素少于 k 个时压入当前元素
            if (stk.size() < k) {
                stk.push(nums[i]);
            }
        }
        int[] ans = new int[stk.size()];
        for (int i = ans.length - 1; i >= 0; --i) {
            // 由于 Deque 头插作栈，倒序弹出还原结果数组
            ans[i] = stk.pop();
        }
        return ans;
    }
}