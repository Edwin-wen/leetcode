// clang-format off
// ============================================================================
// 3152. 特殊数组 II - 方法一：预处理最左特殊数组起点
//
// 【题目描述】
// 如果数组的每一对相邻元素都是两个奇偶性不同的数字，则该数组被认为是一个 特殊数组 。
//
// 你有一个整数数组 nums 和一个二维整数矩阵 queries，对于 queries[i] = [from_i, to_i]，请你帮助你检查 子数组 nums[from_i..to_i] 是不是一个 特殊数组 。
//
// 返回布尔数组 answer，如果 nums[from_i..to_i] 是特殊数组，则 answer[i] 为 true ，否则，answer[i] 为 false 。
//
// 示例 1：
//
// 输入：nums = [3,4,1,2,6], queries = [[0,4]]
//
// 输出：[false]
//
// 解释：
//
// 子数组是 [3,4,1,2,6]。2 和 6 都是偶数。
//
// 示例 2：
//
// 输入：nums = [4,3,1,6], queries = [[0,2],[2,3]]
//
// 输出：[false,true]
//
// 解释：
//
// - 子数组是 [4,3,1]。3 和 1 都是奇数。因此这个查询的答案是 false。
//
// - 子数组是 [1,6]。只有一对：(1,6)，且包含了奇偶性不同的数字。因此这个查询的答案是 true。
//
// 提示：
//
// - 1 <= nums.length <= 10^5
//
// - 1 <= nums[i] <= 10^5
//
// - 1 <= queries.length <= 10^5
//
// - queries[i].length == 2
//
// - 0 <= queries[i][0] <= queries[i][1] <= nums.length - 1
//
// 【算法思路】
// 若每次查询都遍历子数组会导致 O(n * q) 超时，需要预处理支持 O(1) 查询。
// 定义 d[i] 表示以位置 i 结尾的最长特殊子数组的左端点下标，初始 d[i] = i。
// 从左向右扫描：若 nums[i] 与 nums[i-1] 奇偶性不同，则可向左延续，令 d[i] = d[i-1]；否则重新开始 d[i] = i。查询 [from, to] 为特殊数组当且仅当 d[to] <= from。
//
// 【图示推演】
// 以 nums = [4, 3, 1, 6] 为例：
//   下标 i:   0   1   2   3
//   nums[i]:  4   3   1   6  （偶 奇 奇 偶）
//   d[i]:     0   0   2   2
//   查询 [0, 2]: d[2]=2 > 0 -> false；查询 [2, 3]: d[3]=2 <= 2 -> true。
//
// 【复杂度分析】
// 时间复杂度：O(n + q)，其中 n 为数组长度，q 为查询次数。
// 空间复杂度：O(n)，用于存储数组 d。
// ============================================================================
// clang-format on

class Solution {
    public boolean[] isArraySpecial(int[] nums, int[][] queries) {
        int n = nums.length;
        int[] d = new int[n];
        for (int i = 1; i < n; ++i) {
            if (nums[i] % 2 != nums[i - 1] % 2) {
                // 相邻元素奇偶性不同，继承前一个位置的最左特殊起点
                d[i] = d[i - 1];
            } else {
                // 相邻元素奇偶性相同，特殊区间在此断开，起点重置为 i
                d[i] = i;
            }
        }
        int m = queries.length;
        boolean[] ans = new boolean[m];
        for (int i = 0; i < m; ++i) {
            // O(1) 判断区间 [from, to] 是否完全落在同一特殊段内
            ans[i] = d[queries[i][1]] <= queries[i][0];
        }
        return ans;
    }
}