// ============================================================================
// 84. 柱状图中最大的矩形：单调栈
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
//
// 【语言实现说明】
// C# 版本在单次循环内完成面积结算：不额外开辟 left 和 right 数组，而是在弹栈瞬间利用当前下标 i 作为右边界、新栈顶作为左边界直接计算矩形面积，并在 i == Length 时清空栈内剩余柱子。
// ============================================================================

public class Solution {
    public int LargestRectangleArea(int[] height) {
        var stack = new Stack<int>();
        var result = 0;
        var i = 0;
        // i 到达数组末尾后继续循环，用于清空栈中尚未结算的柱子
        while (i < height.Length || stack.Any()) {
            // 若栈空或当前柱子严格更高，则入栈维持单调递增性质
            if (!stack.Any() || (i < height.Length && height[stack.Peek()] < height[i])) {
                stack.Push(i);
                ++i;
            }
            else {
                // 弹出栈顶柱子并即时结算其作为最矮柱时的最大矩形面积
                var previousIndex = stack.Pop();
                // 右边界为 i，左边界为新栈顶（栈空则左侧全不矮于它，宽度为 i）
                var area = height[previousIndex] * (stack.Any() ? (i - stack.Peek() - 1) : i);
                result = Math.Max(result, area);
            }
        }

        return result;
    }
}
