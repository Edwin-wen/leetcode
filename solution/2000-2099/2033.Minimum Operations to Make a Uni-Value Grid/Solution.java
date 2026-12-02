// clang-format off
// ============================================================================
// 2033. 获取单值网格的最小操作数 - 方法一：同余判定 + 中位数贪心
//
// 【算法思路】
// 每次操作只能加减 x，不改变元素对 x 取模的余数；因此网格能变为单值网格的必要且充分条件是所有元素模 x 同余，否则直接返回 -1。
// 将所有元素摊平为一维数组并排序：要使总操作次数 Σ |nums[i] - target| / x 最小，等价于最小化绝对距离之和 Σ |nums[i] - target|，根据中位数定理，取排序后的中位数 mid 作为目标值最优。
//
// 【图示推演】
// 以 grid = [[2, 4], [6, 8]], x = 2 为例：
//   同余校验：全部 mod 2 == 0 ✓
//   摊平排序：[2, 4, 6, 8]，中位数 mid = 6（或 4）
//   操作数：(|2-6| + |4-6| + |6-6| + |8-6|) / 2 = (4+2+0+2)/2 = 4
//
// 【复杂度分析】
// 时间复杂度：O(mn log(mn))，排序所有网格元素。
// 空间复杂度：O(mn)。
// ============================================================================
// clang-format on

class Solution {
    public int minOperations(int[][] grid, int x) {
        int m = grid.length, n = grid[0].length;
        int[] nums = new int[m * n];
        int mod = grid[0][0] % x;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                // 同余校验：任一元素余数不同则直接返回 -1
                if (grid[i][j] % x != mod) {
                    return -1;
                }
                nums[i * n + j] = grid[i][j];
            }
        }
        Arrays.sort(nums);
        // 排序后取中位数作为使总操作数最小的目标值
        int mid = nums[nums.length >> 1];
        int ans = 0;
        for (int v : nums) {
            // 累加每个元素变为中位数所需的操作次数
            ans += Math.abs(v - mid) / x;
        }
        return ans;
    }
}