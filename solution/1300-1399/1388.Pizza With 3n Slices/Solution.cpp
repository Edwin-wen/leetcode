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
public:
    int maxSizeSlices(vector<int>& slices) {
        // 总共需要选出 n = 3n / 3 块互不相邻的披萨
        int n = slices.size() / 3;
        auto g = [&](vector<int>& nums) -> int {
            int m = nums.size();
            int f[m + 1][n + 1];
            memset(f, 0, sizeof f);
            for (int i = 1; i <= m; ++i) {
                for (int j = 1; j <= n; ++j) {
                    // 状态转移：不选当前块 f[i-1][j]，或选当前块并跳过前一块 f[i-2][j-1]+nums[i-1]
                    f[i][j] = max(f[i - 1][j], (i >= 2 ? f[i - 2][j - 1] : 0) + nums[i - 1]);
                }
            }
            return f[m][n];
        };
        vector<int> nums(slices.begin(), slices.end() - 1);
        int a = g(nums);
        nums = vector<int>(slices.begin() + 1, slices.end());
        int b = g(nums);
        // 环形首尾互斥，拆成去尾与去首两段线性数组分别求解取最大
        return max(a, b);
    }
};