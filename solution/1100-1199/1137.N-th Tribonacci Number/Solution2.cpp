// clang-format off
// ============================================================================
// 1137. 第 N 个泰波那契数 - 方法二：矩阵快速幂加速递推
// 【题目描述】
// 泰波那契序列 T_n 定义如下：
//
// T_0 = 0, T_1 = 1, T_2 = 1, 且在 n >= 0 的条件下 T_n+3 = T_n + T_n+1 + T_n+2
//
// 给你整数 n，请返回第 n 个泰波那契数 T_n 的值。
//
// 示例 1：
//
// 输入：n = 4
// 输出：4
// 解释：
// T_3 = 0 + 1 + 1 = 2
// T_4 = 1 + 1 + 2 = 4
//
// 示例 2：
//
// 输入：n = 25
// 输出：1389537
//
// 提示：
//
// - 0 <= n <= 37
//
// - 答案保证是一个 32 位整数，即 answer <= 2^31 - 1。
//
// 【算法思路】
// 将三项线性递推写成矩阵乘法：[T(k), T(k-1), T(k-2)] = [T(k-1), T(k-2), T(k-3)] * M，其中转移矩阵 M = [[1,1,0],[1,0,1],[1,0,0]]。
// 对于 n >= 3，从初始向量 res = [T(2), T(1), T(0)] = [1, 1, 0] 出发，用二进制快速幂计算 res * M^(n-3)，结果向量元素之和即为 T(n)（特判 n=0 返回 0，n<3 返回 1）。
// 【图示推演】
// 递推转移：
// [T(k-1), T(k-2), T(k-3)] * [[1,1,0], [1,0,1], [1,0,0]] = [T(k), T(k-1), T(k-2)]
// 快速幂分解 n-3 的二进制位：若当前位为 1 则 res = res * a，每轮 a = a * a
// 最终 T(n) = res[0][0] + res[0][1] + res[0][2]
// 【复杂度分析】
// 时间复杂度：O(log n)，矩阵大小固定为 3x3，快速幂乘法次数为 O(log n)。
// 空间复杂度：O(1)，仅使用固定大小的 3x3 矩阵。
// ============================================================================
// clang-format on

class Solution {
public:
    int tribonacci(int n) {
        if (n == 0) {
            return 0;
        }
        if (n < 3) {
            return 1;
        }
        // 构造 3x3 状态转移矩阵
        vector<vector<ll>> a = {{1, 1, 0}, {1, 0, 1}, {1, 0, 0}};
        // 矩阵快速幂计算初始向量右乘 a^(n-3)
        vector<vector<ll>> res = pow(a, n - 3);
        return accumulate(res[0].begin(), res[0].end(), 0);
    }

private:
    using ll = long long;
    vector<vector<ll>> mul(vector<vector<ll>>& a, vector<vector<ll>>& b) {
        int m = a.size(), n = b[0].size();
        vector<vector<ll>> c(m, vector<ll>(n));
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                for (int k = 0; k < b.size(); ++k) {
                    c[i][j] += a[i][k] * b[k][j];
                }
            }
        }
        return c;
    }

    vector<vector<ll>> pow(vector<vector<ll>>& a, int n) {
        vector<vector<ll>> res = {{1, 1, 0}};
        while (n) {
            // 二进制快速幂：当前位为 1 时将矩阵累乘到 res
            if (n & 1) {
                res = mul(res, a);
            }
            a = mul(a, a);
            n >>= 1;
        }
        return res;
    }
};