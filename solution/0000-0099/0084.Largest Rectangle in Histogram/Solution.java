// clang-format off
// ============================================================================
// 84. 柱状图中最大的矩形：单调栈
//
// 【题目描述】
// 给定 n 个非负整数，用来表示柱状图中各个柱子的高度。每个柱子彼此相邻，且宽度为 1 。
//
// 求在该柱状图中，能够勾勒出来的矩形的最大面积。
//
// 示例 1:
//
// [图示见题面]
//
// 输入：heights = [2,1,5,6,2,3]
// 输出：10
// 解释：最大的矩形为图中红色区域，面积为 10
//
// 示例 2：
//
// [图示见题面]
//
// 输入： heights = [2,4]
// 输出： 4
//
// 提示：
//
// - 1
//
// - 0
//
// 【算法思路】
// 枚举每根柱子 heights[i] 作为矩形的最低高度，矩形能向左右扩展的最大宽度由两侧「第一个严格矮于 heights[i]」的下标 left[i] 和 right[i] 决定，面积为 heights[i] * (right[i] - left[i] - 1)。
// 维护一个栈内高度单调递增的下标栈：遍历到柱子 i 时，不断弹出栈顶高度 >= heights[i] 的柱子，这些被弹出柱子的右侧首个更矮边界即为 i；弹出结束后，新的栈顶即为 i 左侧首个更矮边界。
//
// 【图示推演】
// 示例：heights = [2, 1, 5, 6, 2, 3]
// i=0(h=2): 栈空 -> left[0]=-1, 入栈 [0]
// i=1(h=1): 弹出 0 -> right[0]=1; 栈空 -> left[1]=-1, 入栈 [1]
// i=2(h=5): 5>1 -> left[2]=1, 入栈 [1,2]
// i=3(h=6): 6>5 -> left[3]=2, 入栈 [1,2,3]
// i=4(h=2): 弹出 3(right[3]=4), 弹出 2(right[2]=4); 栈顶1 -> left[4]=1, 入栈 [1,4]
// i=5(h=3): 3>2 -> left[5]=4, 入栈 [1,4,5]，未弹出元素 right 默认为 n=6
// 最大面积出现在 i=2(h=5, left=1, right=4): 5 * (4 - 1 - 1) = 10
//
// 【复杂度分析】
// 时间复杂度：O(n)，每根柱子最多入栈和出栈各一次；空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
    public int largestRectangleArea(int[] heights) {
        int res = 0, n = heights.length;
        Deque<Integer> stk = new ArrayDeque<>();
        int[] left = new int[n];
        int[] right = new int[n];
        // right 默认置为 n，涵盖右侧没有更矮柱子的情况
        Arrays.fill(right, n);
        for (int i = 0; i < n; ++i) {
            // 维护严格递增栈，栈顶高度 >= heights[i] 时确定其右边界为 i
            while (!stk.isEmpty() && heights[stk.peek()] >= heights[i]) {
                right[stk.pop()] = i;
            }
            // 此时的栈顶即为 i 左侧第一个严格更矮的柱子下标
            left[i] = stk.isEmpty() ? -1 : stk.peek();
            stk.push(i);
        }
        for (int i = 0; i < n; ++i) {
            // 依据左右开区间 (left[i], right[i]) 宽度计算对应矩形面积
            res = Math.max(res, heights[i] * (right[i] - left[i] - 1));
        }
        return res;
    }
}