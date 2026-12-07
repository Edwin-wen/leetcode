// clang-format off
// ============================================================================
// 1714. 数组中特殊等间距元素的和 - 方法一：分块（根号分治 + 后缀和预处理）
//
// 【题目描述】
// 给定一个索引从 0 开始的整数类型数组 nums ，包含 n 个非负整数。
//
// 另外给定一个（包含查询指令的）数组 queries ，其中 queries[i] = [x_i, y_i]。 第 i 个查询指令的答案是 nums[j] 中满足该条件的所有元素的和： x_i <= j < n 且 (j - x_i) 能被 y_i 整除。
//
// 返回一个数组 answer，其中 answer.length == queries.length 且 answer[i] 是第 i 个查询指令的答案对 10^9 + 7 取模。
//
// 示例 1:
//
// 输入: nums = [0,1,2,3,4,5,6,7], queries = [[0,3],[5,1],[4,2]]
// 输出: [9,18,10]
// 解释: 每次查询的答案如下：
// 1) 符合查询条件的索引 j 有 0、 3 和 6。 nums[0] + nums[3] + nums[6] = 9
// 2) 符合查询条件的索引 j 有 5、 6 和 7。 nums[5] + nums[6] + nums[7] = 18
// 3) 符合查询条件的索引 j 有 4 和 6。 nums[4] + nums[6] = 10
//
// 示例 2:
//
// 输入: nums = [100,200,101,201,102,202,103,203], queries = [[0,7]]
// 输出: [303]
//
// 提示：
//
// - n == nums.length
//
// - 1 <= n <= 5 * 10^4
//
// - 0 <= nums[i] <= 10^9
//
// - 1 <= queries.length <= 1.5 * 10^5
//
// - 0 <= x_i < n
//
// - 1 <= y_i <= 5 * 10^4
//
// 【算法思路】
// 设数组长度为 n，取阈值 m = floor(sqrt(n)) 将查询按步长 y 分为两类：
// 1. 小步长 (y <= m)：预处理二维后缀和表 suf[i][j]，表示从下标 j 出发、步长为 i 的元素和，查询时直接 O(1) 查表返回 suf[y][x]。
// 2. 大步长 (y > m)：每次跳转步长超过 sqrt(n)，最多累加 sqrt(n) 个元素，直接按步长暴力扫描求和并取模。
//
// 【图示推演】
// 例：nums = [0, 1, 2, 3, 4, 5, 6, 7], n = 8, m = floor(sqrt(8)) = 2
// 预处理步长 i = 2 的后缀和（从右向左递推 suf[2][j] = suf[2][min(n, j+2)] + nums[j]）：
//   j:      0   1   2   3   4   5   6   7
//   nums:   0   1   2   3   4   5   6   7
//   suf[2]: 12  16  12  15  10  12  6   7
// 查询 [4, 2]：y=2 <= m -> 直接查表 suf[2][4] = 10
// 查询 [0, 3]：y=3 > m  -> 暴力步进 j = 0, 3, 6 -> 0 + 3 + 6 = 9
//
// 【复杂度分析】
// - 时间复杂度：O((n + q) * sqrt(n))，预处理耗时 O(n * sqrt(n))，每次大步长查询耗时 O(sqrt(n))，q 为查询次数。
// - 空间复杂度：O(n * sqrt(n))，用于存储步长 1..sqrt(n) 的后缀和数组 suf。
// ============================================================================
// clang-format on

class Solution {
    public int[] solve(int[] nums, int[][] queries) {
        int n = nums.length;
        // 取根号分治阈值 m = floor(sqrt(n))
        int m = (int) Math.sqrt(n);
        final int mod = (int) 1e9 + 7;
        int[][] suf = new int[m + 1][n + 1];
        for (int i = 1; i <= m; ++i) {
            for (int j = n - 1; j >= 0; --j) {
                // 逆序递推步长为 i、起点为 j 的后缀和
                suf[i][j] = (suf[i][Math.min(n, j + i)] + nums[j]) % mod;
            }
        }
        int k = queries.length;
        int[] ans = new int[k];
        for (int i = 0; i < k; ++i) {
            int x = queries[i][0];
            int y = queries[i][1];
            if (y <= m) {
                // 小步长直接 O(1) 查表
                ans[i] = suf[y][x];
            } else {
                int s = 0;
                for (int j = x; j < n; j += y) {
                    // 大步长直接按步长 y 暴力累加
                    s = (s + nums[j]) % mod;
                }
                ans[i] = s;
            }
        }
        return ans;
    }
}