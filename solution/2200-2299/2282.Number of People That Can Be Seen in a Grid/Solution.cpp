// clang-format off
// ============================================================================
// 2282. 在一个网格中可以看到的人数 - 方法一：单调栈
//
// 【算法思路】
// 每个位置向右看和向下看彼此独立，可分别对每一行和每一列求解一维「向右能看到的人数」，再将对应位置结果相加。
// 对于一维数组 nums，从右向左维护一个栈顶到栈底严格递增的单调栈 stk：
// 遍历到 nums[i] 时，所有比 nums[i] 矮的栈顶元素均可被看到且会被 nums[i] 挡住，逐一弹栈并累加可见人数；若弹栈后栈非空，还能看到第一个不低于自己的人（计数再加 1）；随后弹出与 nums[i] 等高的栈顶（防止左侧更远的人重复看到两个等高者），最后将 nums[i] 入栈。
//
// 【图示推演】
// 以单行 [3, 1, 4, 2, 5] 从右向左处理为例：
//   i=4 (5): 栈空 -> ans[4]=0, 栈=[5]
//   i=3 (2): 栈顶 5>=2 -> 看到 5, ans[3]=1, 栈=[5, 2]
//   i=2 (4): 弹出 2 (+1), 栈顶 5>=4 (+1) -> ans[2]=2, 栈=[5, 4]
//   i=1 (1): 栈顶 4>=1 (+1) -> ans[1]=1, 栈=[5, 4, 1]
//   i=0 (3): 弹出 1 (+1), 栈顶 4>=3 (+1) -> ans[0]=2, 栈=[5, 4, 3]
//
// 【复杂度分析】
// 时间复杂度：O(m * n)，每个元素在行扫描和列扫描中各入栈、出栈至多一次。
// 空间复杂度：O(max(m, n))，用于存储单调栈与临时列数组（不计返回值空间）。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<vector<int>> seePeople(vector<vector<int>>& heights) {
        int m = heights.size(), n = heights[0].size();
        auto f = [](vector<int>& nums) {
            int n = nums.size();
            vector<int> ans(n);
            stack<int> stk;
            for (int i = n - 1; ~i; --i) {
                // 比当前人矮的均可看到且会遮挡后续视线，弹栈并计数
                while (stk.size() && stk.top() < nums[i]) {
                    ++ans[i];
                    stk.pop();
                }
                // 若栈非空，还能看到右侧第一个不低于自己的人
                if (stk.size()) {
                    ++ans[i];
                }
                // 弹出与当前等高的元素，避免更左侧的人重复看到等高者
                while (stk.size() && stk.top() == nums[i]) {
                    stk.pop();
                }
                stk.push(nums[i]);
            }
            return ans;
        };
        vector<vector<int>> ans;
        for (auto& row : heights) {
            ans.push_back(f(row));
        }
        for (int j = 0; j < n; ++j) {
            vector<int> col;
            for (int i = 0; i < m; ++i) {
                col.push_back(heights[i][j]);
            }
            vector<int> add = f(col);
            for (int i = 0; i < m; ++i) {
                ans[i][j] += add[i];
            }
        }
        return ans;
    }
};