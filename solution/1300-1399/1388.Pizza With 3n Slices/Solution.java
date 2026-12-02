// clang-format off
// ============================================================================
// 1388. 3n 块披萨 - 方法一：动态规划
// 【算法思路】
// 每次选走一块披萨并移走其左右相邻两块，等价于在长度为 3n 的环形数组中选出 n 个互不相邻的元素，使其总和最大。
// 由于环形数组的首尾元素不能同时选择，可将问题拆分为两个线性子问题：去掉尾元素的 slices[0..3n-2] 与去掉首元素的 slices[1..3n-1]，分别求解后取最大值。
// 对线性数组 nums 定义 f[i][j] 表示前 i 个元素中选 j 个不相邻元素的最大和：不选第 i 个元素为 f[i-1][j]，选第 i 个元素为 f[i-2][j-1] + nums[i-1]，两者取大即可。
// 【图示推演】
// 例: slices = [1, 2, 3, 4, 5, 6], n = 2
// 拆分线性段 A = [1,2,3,4,5]: 选 2 个不相邻最大和 -> 3+5=8
// 拆分线性段 B = [2,3,4,5,6]: 选 2 个不相邻最大和 -> 4+6=10
//   B 中 DP: f[3][1]=4, f[5][2]=max(f[4][2], f[3][1]+6)=10
// 取 max(8, 10) = 10
// 【复杂度分析】
// 时间复杂度：O(n^2)，每个线性子问题需填充约 3n * n 个状态。
// 空间复杂度：O(n^2)，用于存储二维 DP 数组 f。
// ============================================================================
// clang-format on

class Solution {
    private int n;

    public int maxSizeSlices(int[] slices) {
        n = slices.length / 3;
        int[] nums = new int[slices.length - 1];
        // 拆分为去首与去尾两个线性数组，消除环形首尾相邻约束
        System.arraycopy(slices, 1, nums, 0, nums.length);
        int a = g(nums);
        System.arraycopy(slices, 0, nums, 0, nums.length);
        int b = g(nums);
        // 两段线性子问题的最大和取较大值
        return Math.max(a, b);
    }

    private int g(int[] nums) {
        int m = nums.length;
        int[][] f = new int[m + 1][n + 1];
        for (int i = 1; i <= m; ++i) {
            for (int j = 1; j <= n; ++j) {
                // 状态转移：不选第 i 块与选第 i 块两者取最大
                f[i][j] = Math.max(f[i - 1][j], (i >= 2 ? f[i - 2][j - 1] : 0) + nums[i - 1]);
            }
        }
        return f[m][n];
    }
}