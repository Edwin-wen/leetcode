// clang-format off
// ============================================================================
// 70. 爬楼梯 - 方法二：矩阵快速幂加速递推
//
// 【题目描述】
// 假设你正在爬楼梯。需要 n 阶你才能到达楼顶。
//
// 每次你可以爬 1 或 2 个台阶。你有多少种不同的方法可以爬到楼顶呢？
//
// 示例 1：
//
// 输入：n = 2
// 输出：2
// 解释：有两种方法可以爬到楼顶。
// 1. 1 阶 + 1 阶
// 2. 2 阶
//
// 示例 2：
//
// 输入：n = 3
// 输出：3
// 解释：有三种方法可以爬到楼顶。
// 1. 1 阶 + 1 阶 + 1 阶
// 2. 1 阶 + 2 阶
// 3. 2 阶 + 1 阶
//
// 提示：
//
// - 1 <= n <= 45
//
// 【算法思路】
// 将斐波那契递推改写为矩阵乘法：[F_n, F_{n-1}] = [F_{n-1}, F_{n-2}] * [[1, 1], [1, 0]]。
// 设初始向量 res = [1, 1]（含第 1 阶和第 0 阶方案数），乘以转移矩阵 a 的 (n - 1) 次幂即可一步跃迁到第 n 阶。
// 利用二进制快速幂计算 a^(n - 1)，将矩阵乘法次数降至 O(log n)，从而显著加速大 n 下的递推。
//
// 【图示推演】
// 以 n = 4 为例，需计算 res * a^3，其中 3 = (11)_2：
// 初始：res = [[1, 1], [0, 0]], a = [[1, 1], [1, 0]]
// 二进制第 0 位为 1：res = res * a = [[2, 1], [0, 0]]；a 自乘得 a^2 = [[2, 1], [1, 1]]
// 二进制第 1 位为 1：res = res * a^2 = [[5, 3], [0, 0]] => res[0][0] = 5
//
// 【复杂度分析】
// 时间复杂度：O(log n)，2x2 矩阵乘法为常数时间，共执行 O(log n) 次；空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
public:
    int climbStairs(int n) {
        // 构造斐波那契状态转移矩阵 [[1, 1], [1, 0]] 并求其 n-1 次幂
        vector<vector<long long>> a = {{1, 1}, {1, 0}};
        return pow(a, n - 1)[0][0];
    }

private:
    vector<vector<long long>> mul(vector<vector<long long>>& a, vector<vector<long long>>& b) {
        // 标准矩阵乘法，结果矩阵维度为 a 的行数 x b 的列数
        int m = a.size(), n = b[0].size();
        vector<vector<long long>> res(m, vector<long long>(n));
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                for (int k = 0; k < a[0].size(); ++k) {
                    res[i][j] += a[i][k] * b[k][j];
                }
            }
        }
        return res;
    }

    vector<vector<long long>> pow(vector<vector<long long>>& a, int n) {
        // res 首行存放初始向量 [1, 1]，按二进制位快速累乘转移矩阵
        vector<vector<long long>> res = {{1, 1}, {0, 0}};
        while (n) {
            if (n & 1) {
                res = mul(res, a);
            }
            a = mul(a, a);
            n >>= 1;
        }
        return res;
    }
};