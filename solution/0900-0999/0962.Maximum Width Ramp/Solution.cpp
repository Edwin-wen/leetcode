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
public:
    int maxWidthRamp(vector<int>& nums) {
        int n = nums.size();
        stack<int> stk;
        for (int i = 0; i < n; ++i) {
            // 维护从栈底到栈顶严格递减的候选左端点下标栈
            if (stk.empty() || nums[stk.top()] > nums[i]) stk.push(i);
        }
        int ans = 0;
        for (int i = n - 1; i; --i) {
            // 从右向左匹配右端点，满足坡条件则弹出栈顶并更新最大宽度
            while (!stk.empty() && nums[stk.top()] <= nums[i]) {
                ans = max(ans, i - stk.top());
                stk.pop();
            }
            // 栈空说明所有候选左端点均已匹配完毕，提前退出
            if (stk.empty()) break;
        }
        return ans;
    }
};