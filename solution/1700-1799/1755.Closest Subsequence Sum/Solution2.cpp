// clang-format off
// ============================================================================
// 1755. 最接近目标值的子序列和 - 方法二：折半枚举 + 二分查找（简洁实现）
//
// 【算法思路】
// 与方法一核心思想相同，将数组从中间拆分为左右两半，分别用 DFS 收集所有子序列和（部分语言用哈希集合去重）。
// 将右半部分子序列和排序后，枚举每个左半部分和 x，利用二分查找定位第一个 >= goal - x 的位置。
// 检查该位置及其前一个位置与目标值 goal - x 的绝对差，取所有候选中的最小值。
//
// 【图示推演】
// 以 nums = [7, -9, 15, -2], goal = -5 为例：
//   左半 [7, -9]  -> left = {0, 7, -9, -2}
//   右半 [15, -2] -> right 排序后 = [-2, 0, 13, 15]
//   x = -2 -> target = -5 - (-2) = -3 -> 二分定位 idx=0 (值 -2) -> 差值 |-3 - (-2)| = 1
//   全局最小绝对差为 1
//
// 【复杂度分析】
// 时间复杂度：O(n * 2^(n/2))，折半枚举后排序与二分查找决定主导复杂度。
// 空间复杂度：O(2^(n/2))，用于存储两半的子序列和集合。
// ============================================================================
// clang-format on

class Solution {
public:
    int minAbsDifference(vector<int>& nums, int goal) {
        int n = nums.size();
        vector<int> left;
        vector<int> right;
        // 折半递归枚举左右两半的子序列和
        dfs(nums, left, 0, n >> 1, 0);
        dfs(nums, right, n >> 1, n, 0);
        sort(right.begin(), right.end());
        int ans = INT_MAX;
        for (int x : left) {
            int y = goal - x;
            // 使用 lower_bound 二分定位首个 >= y 的元素下标
            int idx = lower_bound(right.begin(), right.end(), y) - right.begin();
            // 分别检查 idx 与 idx-1 处的绝对差并更新最小值
            if (idx < right.size()) ans = min(ans, abs(y - right[idx]));
            if (idx) ans = min(ans, abs(y - right[idx - 1]));
        }
        return ans;
    }

private:
    void dfs(vector<int>& arr, vector<int>& res, int i, int n, int s) {
        if (i == n) {
            res.emplace_back(s);
            return;
        }
        // DFS 分别递归不选与选择 arr[i] 两个分支
        dfs(arr, res, i + 1, n, s);
        dfs(arr, res, i + 1, n, s + arr[i]);
    }
};