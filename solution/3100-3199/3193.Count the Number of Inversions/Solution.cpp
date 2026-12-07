// clang-format off
// ============================================================================
// 3193. 统计逆序对的数目 - 方法一：动态规划
//
// 【算法思路】
// 定义 f[i][j] 表示前 i+1 个位置（即下标 0..i）构成相对排列且逆序对恰好为 j 的方案数。
// 考虑第 i 个数与前面 i 个数的相对大小：若它比前面 k 个数小（0 <= k <= min(i, j)），则新增 k 个逆序对，状态转移为 f[i][j] = sum(f[i-1][j-k])。
// 对于有前缀逆序对约束 req[i] >= 0 的位置，只计算 j = req[i] 这一状态，其余 j 保持为 0；若 req[0] > 0 则直接无解返回 0。
//
// 【图示推演】
// 示例：n = 3, requirements = [[2,2], [0,0]] -> req = [0, -1, 2], m = 2
// i=0: f[0][0] = 1（单元素前缀逆序对必为 0）
// i=1 (无约束, k∈[0,1]): f[1][0]=1, f[1][1]=1, f[1][2]=0
// i=2 (约束 j=2, k∈[0,2]): f[2][2] = f[1][2] + f[1][1] + f[1][0] = 0 + 1 + 1 = 2
// 答案 f[2][2] = 2（对应排列 [2,0,1] 与 [1,2,0]）
//
// 【复杂度分析】
// - 时间复杂度：O(n * m * min(n, m))，其中 m 为 requirements 中逆序对数的最大值（m <= 400）。
// - 空间复杂度：O(n * m)，用于存储二维 DP 数组 f。
// ============================================================================
// clang-format on

class Solution {
public:
    int numberOfPermutations(int n, vector<vector<int>>& requirements) {
        // req[i] 记录前缀 [0..i] 要求的逆序对数，-1 表示无约束
        vector<int> req(n, -1);
        int m = 0;
        for (const auto& r : requirements) {
            req[r[0]] = r[1];
            m = max(m, r[1]);
        }
        // 长度为 1 的前缀不可能有正数个逆序对，直接返回 0
        if (req[0] > 0) {
            return 0;
        }
        req[0] = 0;
        const int mod = 1e9 + 7;
        vector<vector<int>> f(n, vector<int>(m + 1, 0));
        f[0][0] = 1;
        for (int i = 1; i < n; ++i) {
            int l = 0, r = m;
            // 若当前位置有约束，则仅计算 j = req[i] 这一列
            if (req[i] >= 0) {
                l = r = req[i];
            }
            for (int j = l; j <= r; ++j) {
                // 枚举第 i 个数新产生的逆序对个数 k 并累加转移
                for (int k = 0; k <= min(i, j); ++k) {
                    f[i][j] = (f[i][j] + f[i - 1][j - k]) % mod;
                }
            }
        }
        return f[n - 1][req[n - 1]];
    }
};