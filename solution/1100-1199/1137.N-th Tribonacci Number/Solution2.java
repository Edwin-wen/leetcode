// clang-format off
// ============================================================================
// 1137. 第 N 个泰波那契数 - 方法二：矩阵快速幂加速递推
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
    public int tribonacci(int n) {
        if (n == 0) {
            return 0;
        }
        if (n < 3) {
            return 1;
        }
        // 定义 3x3 转移矩阵
        int[][] a = {{1, 1, 0}, {1, 0, 1}, {1, 0, 0}};
        int[][] res = pow(a, n - 3);
        int ans = 0;
        for (int x : res[0]) {
            ans += x;
        }
        return ans;
    }

    private int[][] mul(int[][] a, int[][] b) {
        int m = a.length, n = b[0].length;
        int[][] c = new int[m][n];
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                for (int k = 0; k < b.length; ++k) {
                    // 计算矩阵乘积元素
                    c[i][j] += a[i][k] * b[k][j];
                }
            }
        }
        return c;
    }

    private int[][] pow(int[][] a, int n) {
        int[][] res = {{1, 1, 0}};
        while (n > 0) {
            // 快速幂核心循环：按指数二进制位累乘
            if ((n & 1) == 1) {
                res = mul(res, a);
            }
            a = mul(a, a);
            n >>= 1;
        }
        return res;
    }
}