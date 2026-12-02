// clang-format off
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
// clang-format on

class Solution {
    private final int mod = (int) 1e9 + 7;
    // 预定义 10x10 骑士转移矩阵，base[j][i]=1 表示可从 j 跳至 i
    private final int[][] base = {{0, 0, 0, 0, 1, 0, 1, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 1, 0, 1, 0},
        {0, 0, 0, 0, 0, 0, 0, 1, 0, 1}, {0, 0, 0, 0, 1, 0, 0, 0, 1, 0},
        {1, 0, 0, 1, 0, 0, 0, 0, 0, 1}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
        {1, 1, 0, 0, 0, 0, 0, 1, 0, 0}, {0, 0, 1, 0, 0, 0, 1, 0, 0, 0},
        {0, 1, 0, 1, 0, 0, 0, 0, 0, 0}, {0, 0, 1, 0, 1, 0, 0, 0, 0, 0}};

    public int knightDialer(int n) {
        int[][] res = pow(base, n - 1);
        int ans = 0;
        for (int x : res[0]) {
            ans = (ans + x) % mod;
        }
        return ans;
    }

    // 带模矩阵乘法，转为 long 相乘防止 32 位整数溢出
    private int[][] mul(int[][] a, int[][] b) {
        int m = a.length, n = b[0].length;
        int[][] c = new int[m][n];
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                for (int k = 0; k < b.length; ++k) {
                    c[i][j] = (int) ((c[i][j] + 1L * a[i][k] * b[k][j] % mod) % mod);
                }
            }
        }
        return c;
    }

    // 二进制快速幂累乘转移矩阵，将结果直接作用在初始全 1 行向量上
    private int[][] pow(int[][] a, int n) {
        int[][] res = new int[1][a.length];
        Arrays.fill(res[0], 1);
        while (n > 0) {
            if ((n & 1) == 1) {
                res = mul(res, a);
            }
            a = mul(a, a);
            n >>= 1;
        }
        return res;
    }
}
