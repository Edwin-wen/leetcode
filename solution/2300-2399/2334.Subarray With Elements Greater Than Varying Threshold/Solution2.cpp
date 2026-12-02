// clang-format off
// ============================================================================
// 2334. 元素值大于变化阈值的子数组 - 方法二：单调栈
// 【算法思路】
// 使用单调递增栈分别预处理每个位置 i 左侧第一个严格小于 nums[i] 的下标 left[i]（默认 -1）和右侧第一个严格小于 nums[i] 的下标 right[i]（默认 n）。
// 则以 nums[i] 为最小值的最长连续子数组长度为 k = right[i] - left[i] - 1。
// 遍历每个位置 i，若 nums[i] > threshold / k，则直接返回 k；若均不满足则返回 -1。
// 【图示推演】
// nums = [1, 3, 4, 3, 1], threshold = 6
// left  = [-1, 0, 1, 0, -1]
// right = [ 5, 4, 3, 4,  5]
// i=1(v=3): k = 4 - 0 - 1 = 3, 3 > 6 / 3 = 2 => 返回 3
// 【复杂度分析】
// 时间复杂度：O(n)，每个元素入栈出栈各一次。
// 空间复杂度：O(n)，left、right 数组与单调栈各占 O(n) 空间。
// ============================================================================
// clang-format on

class Solution {
public:
    int validSubarraySize(vector<int>& nums, int threshold) {
        int n = nums.size();
        vector<int> left(n, -1);
        vector<int> right(n, n);
        stack<int> stk;
        for (int i = 0; i < n; ++i) {
            int v = nums[i];
            // 单调递增栈求每个位置左侧第一个更小元素下标 left[i]
            while (!stk.empty() && nums[stk.top()] >= v) stk.pop();
            if (!stk.empty()) left[i] = stk.top();
            stk.push(i);
        }
        stk = stack<int>();
        for (int i = n - 1; ~i; --i) {
            int v = nums[i];
            // 倒序单调栈求右侧第一个更小元素下标 right[i]
            while (!stk.empty() && nums[stk.top()] >= v) stk.pop();
            if (!stk.empty()) right[i] = stk.top();
            stk.push(i);
        }
        for (int i = 0; i < n; ++i) {
            int v = nums[i];
            int k = right[i] - left[i] - 1;
            // 以 nums[i] 为最小值的最长段长 k，满足阈值条件即返回
            if (v > threshold / k) return k;
        }
        return -1;
    }
};