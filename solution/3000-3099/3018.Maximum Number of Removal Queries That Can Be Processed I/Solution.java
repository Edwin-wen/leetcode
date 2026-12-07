// clang-format off
// ============================================================================
// 3018. 可处理的最大删除操作数 I - 方法一：区间动态规划
// 【算法思路】
// 由于每次操作只能删除当前数组的首元素或尾元素，任意时刻尚未被删除的元素必然构成原数组的一个连续区间 [i, j]。
// 定义 f[i][j] 表示当剩余区间为 [i, j] 时最多已处理的查询数：它可由删去左端 nums[i - 1]（从 f[i - 1][j] 转移）或删去右端 nums[j + 1]（从 f[i][j + 1] 转移）得到；若已达 m 则直接返回 m，否则最终尝试用单元素区间 [i, i] 再匹配一次查询。
// 【图示推演】
// 以 nums = [1, 2, 3], queries = [1, 2, 3] 为例：
//   初始 f[0][2] = 0
//   删左端 nums[0]=1 >= queries[0]=1 -> f[1][2] = 1
//   删左端 nums[1]=2 >= queries[1]=2 -> f[2][2] = 2
//   收尾单元素 nums[2]=3 >= queries[2]=3 -> ans = 2 + 1 = 3。
// 【复杂度分析】
// 时间复杂度 O(n^2)，枚举所有区间 [i, j]；空间复杂度 O(n^2)。
// ============================================================================
// clang-format on

class Solution {
    public int maximumProcessableQueries(int[] nums, int[] queries) {
        int n = nums.length;
        int[][] f = new int[n][n];
        int m = queries.length;
        for (int i = 0; i < n; ++i) {
            for (int j = n - 1; j >= i; --j) {
                if (i > 0) {
                    // 尝试由删除左端元素 nums[i - 1] 从 f[i - 1][j] 转移
                    f[i][j] = Math.max(
                        f[i][j], f[i - 1][j] + (nums[i - 1] >= queries[f[i - 1][j]] ? 1 : 0));
                }
                if (j + 1 < n) {
                    // 尝试由删除右端元素 nums[j + 1] 从 f[i][j + 1] 转移
                    f[i][j] = Math.max(
                        f[i][j], f[i][j + 1] + (nums[j + 1] >= queries[f[i][j + 1]] ? 1 : 0));
                }
                if (f[i][j] == m) {
                    return m;
                }
            }
        }
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            // 枚举最后剩余的单元素区间 [i, i]，尝试再处理一个查询
            ans = Math.max(ans, f[i][i] + (nums[i] >= queries[f[i][i]] ? 1 : 0));
        }
        return ans;
    }
}