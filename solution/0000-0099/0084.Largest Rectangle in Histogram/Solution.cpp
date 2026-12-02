// clang-format off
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
// ============================================================================
// clang-format on

class Solution {
public:
    int largestRectangleArea(vector<int>& heights) {
        int res = 0, n = heights.size();
        stack<int> stk;
        // left 默认 -1、right 默认 n，对应左右不存在更矮柱子的哨兵边界
        vector<int> left(n, -1);
        vector<int> right(n, n);
        for (int i = 0; i < n; ++i) {
            // 遇到更矮或等高柱子 i 时，栈顶元素的右边界即为 i
            while (!stk.empty() && heights[stk.top()] >= heights[i]) {
                right[stk.top()] = i;
                stk.pop();
            }
            // 弹出所有 >= heights[i] 的元素后，栈顶即为 i 左侧最近更矮柱子
            if (!stk.empty()) left[i] = stk.top();
            stk.push(i);
        }
        for (int i = 0; i < n; ++i)
            // 以第 i 根柱为最低高度计算最大扩展面积
            res = max(res, heights[i] * (right[i] - left[i] - 1));
        return res;
    }
};