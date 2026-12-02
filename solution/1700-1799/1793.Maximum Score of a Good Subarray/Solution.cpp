// clang-format off
// ============================================================================
// 1793. 好子数组的最大分数 - 方法一：单调栈
//
// 【算法思路】
// 枚举每个元素 nums[i] 作为子数组的最小值，利用单调递增栈分别求出其左侧第一个更小元素位置 left[i] 与右侧第一个更小（或小于等于）元素位置 right[i]。
// 则 nums[i] 作为最小值能向左右延伸的最大开区间为 (left[i], right[i])，对应长度为 right[i] - left[i] - 1。
// 若该区间包含下标 k（即 left[i] + 1 <= k <= right[i] - 1），则用 nums[i] * (right[i] - left[i] - 1) 更新最大分数。
//
// 【图示推演】
// 以 nums = [1, 4, 3, 7, 4, 5], k = 3 为例：
//   单调栈求得 i=2 (值 3)：left[2]=0, right[2]=6 -> 控制区间 [1, 5]
//   检查 1 <= k=3 <= 5 合法 -> 分数 = 3 * (6 - 0 - 1) = 15
//   i=3 (值 7)：控制区间 [3, 3] -> 分数 7 * 1 = 7；最终最大分数为 15
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个元素最多入栈出栈各一次。
// 空间复杂度：O(n)，用于存储 left、right 数组及单调栈。
// ============================================================================
// clang-format on

class Solution {
public:
    int maximumScore(vector<int>& nums, int k) {
        int n = nums.size();
        vector<int> left(n, -1);
        vector<int> right(n, n);
        stack<int> stk;
        for (int i = 0; i < n; ++i) {
            int v = nums[i];
            // 单调递增栈：求出每个元素左侧第一个严格小于它的位置 left[i]
            while (!stk.empty() && nums[stk.top()] >= v) {
                stk.pop();
            }
            if (!stk.empty()) {
                left[i] = stk.top();
            }
            stk.push(i);
        }
        stk = stack<int>();
        for (int i = n - 1; i >= 0; --i) {
            int v = nums[i];
            // 反向单调栈：求出每个元素右侧第一个严格小于它的位置 right[i]
            while (!stk.empty() && nums[stk.top()] > v) {
                stk.pop();
            }
            if (!stk.empty()) {
                right[i] = stk.top();
            }
            stk.push(i);
        }
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            // 仅当控制区间覆盖下标 k 时，用 nums[i] * 区间长度更新答案
            if (left[i] + 1 <= k && k <= right[i] - 1) {
                ans = max(ans, nums[i] * (right[i] - left[i] - 1));
            }
        }
        return ans;
    }
};