// clang-format off
// ============================================================================
// 509. 斐波那契数 - 方法二：矩阵快速幂加速递推
//
// 【算法思路】
// 递推关系 [F(n), F(n-1)] = [F(n-1), F(n-2)] * [[1, 1], [1, 0]]，由此得到 [F(n+1), F(n)] = [1, 0] * [[1, 1], [1, 0]]^n。
// 使用快速幂按二进制位分解指数 n，在 O(log n) 次 2x2 矩阵乘法内求得幂次结果，最终取第 [0][1] 项即为 F(n)。
//
// 【图示推演】
// 转移矩阵 A = [[1, 1], [1, 0]]，以 n = 5 (二进制 101) 为例：
// 初始 res = [[1, 0]]（或单位矩阵 I），base = A
// bit 0 为 1 -> res = res * A；A = A^2
// bit 1 为 0 -> 跳过乘 res；A = A^4
// bit 2 为 1 -> res = res * A^4 -> res[0][1] 即 F(5) = 5
//
// 【复杂度分析】
// 时间复杂度 O(log n)，空间复杂度 O(1)。
// ============================================================================
// clang-format on

class Solution {
    public int fib(int n) {
        // 定义 2x2 状态转移矩阵，最终取第 0 行第 1 列
        int[][] a = {{1, 1}, {1, 0}};
        return pow(a, n)[0][1];
    }

    private int[][] mul(int[][] a, int[][] b) {
        int m = a.length, n = b[0].length;
        int[][] c = new int[m][n];
        // 按矩阵乘法定义计算 c = a * b
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                for (int k = 0; k < b.length; ++k) {
                    c[i][j] = c[i][j] + a[i][k] * b[k][j];
                }
            }
        }
        return c;
    }

    private int[][] pow(int[][] a, int n) {
        int[][] res = {{1, 0}};
        while (n > 0) {
            // 二进制快速幂：奇数次时将当前幂次乘入 res
            if ((n & 1) == 1) {
                res = mul(res, a);
            }
            a = mul(a, a);
            n >>= 1;
        }
        return res;
    }
}
