// clang-format off
// ============================================================================
// 2263. 数组变为有序的最小操作次数 - 方法一：动态规划
//
// 【算法思路】
// 将数组变为非递减或非递增的最小操作次数，可通过分别求「变为非递减」与「反转数组后变为非递减」的最小代价并取较小值得到。
// 定义 f[i][j] 表示前 i 个元素变为非递减序列且第 i 个元素改为 j 时的最小操作次数，转移方程为 f[i][j] = min(f[i-1][k] | 0 <= k <= j) + |nums[i-1] - j|。
// 内层按 j 从 0 到 1000 递增枚举时，用变量 mi 动态维护前缀最小值 min(f[i-1][0..j])，使单次状态转移降至 O(1)。
//
// 【图示推演】
// 以 nums = [3, 2, 4] 求非递减为例（展示部分 j）：
//   i=1 (x=3): f[1][2]=1, f[1][3]=0, f[1][4]=1
//   i=2 (x=2): 前缀最小 mi 在 j=2 时为 1 -> f[2][2]=1+|2-2|=1；
//              在 j=3 时 mi=0 -> f[2][3]=0+|2-3|=1
//   i=3 (x=4): 在 j=4 时 mi=min(f[2][0..4])=1 -> f[3][4]=1+|4-4|=1
// 反转后 nums = [4, 2, 3] 同理求非递减，最后取两者最小值。
//
// 【复杂度分析】
// 时间复杂度：O(n * M)，其中 n 为数组长度，M = 1001 为元素值域大小。
// 空间复杂度：O(n * M)，用于存储二维 DP 状态表 f。
// ============================================================================
// clang-format on

class Solution {
    public int convertArray(int[] nums) {
        // 取变为非递减与反转后变为非递减（即非递增）的较小代价
        return Math.min(solve(nums), solve(reverse(nums)));
    }

    private int solve(int[] nums) {
        int n = nums.length;
        int[][] f = new int[n + 1][1001];
        for (int i = 1; i <= n; ++i) {
            int mi = 1 << 30;
            for (int j = 0; j <= 1000; ++j) {
                // 动态维护上一行的前缀最小值 min(f[i-1][0..j])
                mi = Math.min(mi, f[i - 1][j]);
                // 状态转移：前缀最小代价加上将当前元素改为 j 的绝对差
                f[i][j] = mi + Math.abs(j - nums[i - 1]);
            }
        }
        int ans = 1 << 30;
        for (int x : f[n]) {
            ans = Math.min(ans, x);
        }
        return ans;
    }

    private int[] reverse(int[] nums) {
        for (int i = 0, j = nums.length - 1; i < j; ++i, --j) {
            int t = nums[i];
            nums[i] = nums[j];
            nums[j] = t;
        }
        return nums;
    }
}