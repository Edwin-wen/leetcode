// clang-format off
// ============================================================================
// 1906. 查询差绝对值的最小值 - 方法一：值域前缀和
//
// 【算法思路】
// 注意到元素值域非常小（1 <= nums[i] <= 100），可以预处理二维前缀和 preSum[i][v]，表示 nums 前 i 个元素中数值 v 出现的次数。
// 回答查询 [left, right] 时，按值域 j = 1..100 从小到大遍历：若 preSum[right + 1][j] > preSum[left][j]，说明数值 j 在该子数组中至少出现一次。
// 记录上一个出现的数值 last，相邻两个出现值的差 j - last 的最小值即为答案；若区间内不同值少于 2 个则返回 -1。
//
// 【图示推演】
// 示例: nums = [1, 3, 4, 8], query = [0, 3]
// 扫描 j=1..100，在 [0,3] 中出现过的值依次为: 1, 3, 4, 8
// 相邻差值: 3-1=2, 4-3=1, 8-4=4 -> 最小差绝对值 = 1
//
// 【复杂度分析】
// - 时间复杂度：O((m + q) * C)，其中 m 为 nums 长度，q 为查询数，C = 100 为值域大小。
// - 空间复杂度：O(m * C)，用于存储值域前缀和数组。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> minDifference(vector<int>& nums, vector<vector<int>>& queries) {
        int m = nums.size(), n = queries.size();
        vector<vector<int>> preSum(m + 1, vector<int>(101));
        for (int i = 1; i <= m; ++i) {
            for (int j = 1; j <= 100; ++j) {
                int t = nums[i - 1] == j ? 1 : 0;
                // 预处理前缀和：前 i 个元素中数值 j 出现的次数
                preSum[i][j] = preSum[i - 1][j] + t;
            }
        }

        vector<int> ans(n);
        for (int i = 0; i < n; ++i) {
            int left = queries[i][0], right = queries[i][1] + 1;
            int t = 101;
            int last = -1;
            for (int j = 1; j <= 100; ++j) {
                // 前缀差 > 0 说明数值 j 在查询区间 [left, right-1] 内出现过
                if (preSum[right][j] > preSum[left][j]) {
                    if (last != -1) {
                        // 更新相邻两个不同出现值之间的最小绝对差
                        t = min(t, j - last);
                    }
                    last = j;
                }
            }
            if (t == 101) {
                t = -1;
            }
            ans[i] = t;
        }
        return ans;
    }
};