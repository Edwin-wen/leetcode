// clang-format off
// ============================================================================
// 3287. 求出数组中最大序列值 - 方法一：动态规划 + 前后缀分解 + 枚举
// 【算法思路】
// 由于 nums[i] < 2^7 = 128，任意子序列的按位或（OR）结果也在 [0, 127] 内。将长度为 2k 的子序列按分界点 i 拆为前缀 [0..i-1] 选 k 个与后缀 [i..n-1] 选 k 个两部分。
// 用布尔 DP 计算前缀 f[i][j][x]（前 i 个数选 j 个能否 OR 出 x）和后缀 g[i][j][y]（后 n-i 个数选 j 个能否 OR 出 y），最后枚举所有合法分界点 i in [k, n - k] 及可达的 (x, y)，取 x ^ y 的最大值。
// 【图示推演】
// 示例: nums = [2, 6, 7], k = 1
// 前缀 f[1][1]: {2}, f[2][1]: {2, 6}
// 后缀 g[1][1]: {6, 7}, g[2][1]: {7}
// 切点 i=1: 2^6=4, 2^7=5; 切点 i=2: 2^7=5, 6^7=1 -> 最大值为 5
// 【复杂度分析】
// 时间复杂度 O(n * k * m + n * m^2)，空间复杂度 O(n * k * m)，其中 m = 2^7 = 128。
// ============================================================================
// clang-format on

class Solution {
public:
    int maxValue(vector<int>& nums, int k) {
        int m = 1 << 7;
        int n = nums.size();

        // f[i][j][x] 表示前 i 个元素选 j 个能否按位或得到 x
        vector<vector<vector<bool>>> f(n + 1, vector<vector<bool>>(k + 2, vector<bool>(m, false)));
        f[0][0][0] = true;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= k; j++) {
                for (int x = 0; x < m; x++) {
                    if (f[i][j][x]) {
                        // 不选或选 nums[i] 向下一层转移
                        f[i + 1][j][x] = true;
                        f[i + 1][j + 1][x | nums[i]] = true;
                    }
                }
            }
        }

        // g[i][j][y] 表示后缀 [i..n-1] 选 j 个能否按位或得到 y
        vector<vector<vector<bool>>> g(n + 1, vector<vector<bool>>(k + 2, vector<bool>(m, false)));
        g[n][0][0] = true;

        for (int i = n; i > 0; i--) {
            for (int j = 0; j <= k; j++) {
                for (int y = 0; y < m; y++) {
                    if (g[i][j][y]) {
                        g[i - 1][j][y] = true;
                        g[i - 1][j + 1][y | nums[i - 1]] = true;
                    }
                }
            }
        }

        int ans = 0;

        for (int i = k; i <= n - k; i++) {
            for (int x = 0; x < m; x++) {
                if (f[i][k][x]) {
                    for (int y = 0; y < m; y++) {
                        if (g[i][k][y]) {
                            ans = max(ans, x ^ y);
                        // 枚举前后缀分界点 i，合并所有可达的 (x, y) 更新最大异或值
                        }
                    }
                }
            }
        }

        return ans;
    }
};
