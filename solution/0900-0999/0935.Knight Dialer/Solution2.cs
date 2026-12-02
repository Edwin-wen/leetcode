// ============================================================================
// 935. 骑士拨号器 - 方法二：矩阵快速幂加速递推
//
// 【算法思路】
// 方法一中的状态转移是常系数线性递推，可表示为行向量 T(n) = T(n - 1) * base，其中 base 为 10x10 的 0-1 邻接转移矩阵（base[j][i] = 1 当且仅当骑士可从 j 跳到 i）。
// 因此 T(n) = T(1) * base^(n - 1)，其中初始状态行向量 T(1) = [1, 1, ..., 1]。
// 利用矩阵快速幂在 O(log n) 次矩阵乘法内求出 base^(n - 1) 并与初始行向量相乘，最后对结果向量元素求和取模即可。
//
// 【图示推演】
// 令初始行向量 res = [1,1,1,1,1,1,1,1,1,1]，求解 n = 4 即计算 res * base^3：
//   指数 3 的二进制为 (11)_2：
//   1. 最低位为 1 ──> res = res * base, factor = base^2
//   2. 次低位为 1 ──> res = res * base^2 = T(1) * base^3, factor = base^4
//   最终将 res[0] 的 10 个分量相加并对 10^9 + 7 取模即得答案。
//
// 【复杂度分析】
// 时间复杂度：O(k^3 log n)，其中状态维度 k = 10 为常数，故为 O(log n)；空间复杂度：O(k^2) = O(1)。
// ============================================================================

public class Solution {
    private const int mod = 1000000007;
    // 定义 10x10 的骑士跳跃状态转移矩阵 baseMatrix
    private readonly int[][] baseMatrix = {
        new int[] {0, 0, 0, 0, 1, 0, 1, 0, 0, 0},
        new int[] {0, 0, 0, 0, 0, 0, 1, 0, 1, 0},
        new int[] {0, 0, 0, 0, 0, 0, 0, 1, 0, 1},
        new int[] {0, 0, 0, 0, 1, 0, 0, 0, 1, 0},
        new int[] {1, 0, 0, 1, 0, 0, 0, 0, 0, 1},
        new int[] {0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
        new int[] {1, 1, 0, 0, 0, 0, 0, 1, 0, 0},
        new int[] {0, 0, 1, 0, 0, 0, 1, 0, 0, 0},
        new int[] {0, 1, 0, 1, 0, 0, 0, 0, 0, 0},
        new int[] {0, 0, 1, 0, 1, 0, 0, 0, 0, 0}
    };

    public int KnightDialer(int n) {
        int[][] res = Pow(baseMatrix, n - 1);
        int ans = 0;
        foreach (var x in res[0]) {
            ans = (ans + x) % mod;
        }
        return ans;
    }

    // 实现带取模的矩阵乘法，使用 long 避免中间乘积溢出
    private int[][] Mul(int[][] a, int[][] b) {
        int m = a.Length, n = b[0].Length;
        int[][] c = new int[m][];
        for (int i = 0; i < m; i++) {
            c[i] = new int[n];
        }

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                for (int k = 0; k < b.Length; k++) {
                    c[i][j] = (int)((c[i][j] + (long)a[i][k] * b[k][j]) % mod);
                }
            }
        }
        return c;
    }

    // 利用二进制快速幂在 O(log n) 步内计算初始向量乘以 base^(n-1)
    private int[][] Pow(int[][] a, int n) {
        int size = a.Length;
        int[][] res = new int[1][];
        res[0] = new int[size];
        for (int i = 0; i < size; i++) {
            res[0][i] = 1;
        }

        while (n > 0) {
            if (n % 2 == 1) {
                res = Mul(res, a);
            }
            a = Mul(a, a);
            n /= 2;
        }

        return res;
    }
}
