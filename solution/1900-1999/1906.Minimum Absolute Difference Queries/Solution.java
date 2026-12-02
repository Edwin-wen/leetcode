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
    public int[] minDifference(int[] nums, int[][] queries) {
        int m = nums.length, n = queries.length;
        int[][] preSum = new int[m + 1][101];
        for (int i = 1; i <= m; ++i) {
            for (int j = 1; j <= 100; ++j) {
                int t = nums[i - 1] == j ? 1 : 0;
                // 预处理前 i 个数中每个值 j 的出现次数
                preSum[i][j] = preSum[i - 1][j] + t;
            }
        }

        int[] ans = new int[n];
        for (int i = 0; i < n; ++i) {
            int left = queries[i][0], right = queries[i][1] + 1;
            int t = Integer.MAX_VALUE;
            int last = -1;
            for (int j = 1; j <= 100; ++j) {
                // 通过前缀和差分 O(1) 判断数值 j 是否在区间中出现
                if (preSum[right][j] > preSum[left][j]) {
                    if (last != -1) {
                        // 用相邻出现值之差更新最小绝对差
                        t = Math.min(t, j - last);
                    }
                    last = j;
                }
            }
            if (t == Integer.MAX_VALUE) {
                t = -1;
            }
            ans[i] = t;
        }
        return ans;
    }
}