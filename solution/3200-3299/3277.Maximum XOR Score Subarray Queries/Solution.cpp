// clang-format off
// ============================================================================
// 3277. 查询子数组最大异或分数 - 方法一：动态规划
// 【算法思路】
// 观察数组的异或分数定义：每轮相邻异或后长度减 1，因此区间 [i..j] 的异或分数 f[i][j] 满足区间 DP 递推 f[i][j] = f[i][j-1] ^ f[i+1][j]，边界 f[i][i] = nums[i]。
// 查询要求区间 [l..r] 内任意子数组的最大异或分数，再维护二维 DP 数组 g[i][j] 表示 [i..j] 内所有子数组的最大异或分数，转移为 g[i][j] = max(f[i][j], g[i][j-1], g[i+1][j])，预处理后每次查询 O(1) 返回 g[l][r]。
// 【图示推演】
// 示例: nums = [2, 8, 4]
// 长度1: f[0][0]=2, f[1][1]=8, f[2][2]=4
// 长度2: f[0][1]=2^8=10, g[0][1]=max(10,2,8)=10
//        f[1][2]=8^4=12, g[1][2]=max(12,8,4)=12
// 长度3: f[0][2]=10^12=6, g[0][2]=max(6,10,12)=12 -> 查询[0,2]得12
// 【复杂度分析】
// 时间复杂度 O(n^2 + q)，空间复杂度 O(n^2)，其中 n 为数组长度，q 为查询次数。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> maximumSubarrayXor(vector<int>& nums, vector<vector<int>>& queries) {
        int n = nums.size();
        // f[i][j] 表示子数组 nums[i..j] 的异或分数
        vector<vector<int>> f(n, vector<int>(n));
        // g[i][j] 表示 nums[i..j] 内所有子数组的最大异或分数
        vector<vector<int>> g(n, vector<int>(n));
        // 逆序枚举左端点 i，保证 f[i+1][j] 与 g[i+1][j] 已计算
        for (int i = n - 1; i >= 0; --i) {
            f[i][i] = nums[i];
            g[i][i] = nums[i];
            for (int j = i + 1; j < n; ++j) {
                // 由左右两个短 1 的子区间异或得到当前区间异或分数
                f[i][j] = f[i][j - 1] ^ f[i + 1][j];
                // 取当前区间分数与左右子区间最大值的三者最大
                g[i][j] = max({f[i][j], g[i][j - 1], g[i + 1][j]});
            }
        }
        vector<int> ans;
        for (const auto& q : queries) {
            int l = q[0], r = q[1];
            ans.push_back(g[l][r]);
        }
        return ans;
    }
};
