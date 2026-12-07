// clang-format off
// ============================================================================
// 3700. 锯齿形数组的总数 II - 方法一：矩阵快速幂
//
// 【题目描述】
// 给你三个整数 n、l 和 r。
//
// 长度为 n 的锯齿形数组定义如下：
//
// - 每个元素的取值范围为 [l, r]。
//
// - 任意 两个 相邻的元素都不相等。
//
// - 任意 三个 连续的元素不能构成一个 严格递增 或 严格递减 的序列。
//
// 返回满足条件的锯齿形数组的总数。
//
// 由于答案可能很大，请将结果对 10^9 + 7 取余数。
//
// 序列 被称为 严格递增 需要满足：当且仅当每个元素都严格大于它的前一个元素（如果存在）。
//
// 序列 被称为 严格递减 需要满足，当且仅当每个元素都严格小于它的前一个元素（如果存在）。
//
// 示例 1：
//
// 输入：n = 3, l = 4, r = 5
//
// 输出：2
//
// 解释：
//
// 在取值范围 [4, 5] 内，长度为 n = 3 的锯齿形数组只有 2 种：
//
// - [4, 5, 4]
//
// - [5, 4, 5]
//
// 示例 2：
//
// 输入：n = 3, l = 1, r = 3
//
// 输出：10
//
// 解释：
//
// 在取值范围 [1, 3] 内，长度为 n = 3 的锯齿形数组共有 10 种：
//
// - [1, 2, 1], [1, 3, 1], [1, 3, 2]
//
// - [2, 1, 2], [2, 1, 3], [2, 3, 1], [2, 3, 2]
//
// - [3, 1, 2], [3, 1, 3], [3, 2, 3]
//
// 所有数组均符合锯齿形条件。
//
// 提示：
//
// - 3 <= n <= 10^9
//
// - 1 <= l < r <= 75
//
// 【算法思路】
// 1. 数组长度 n <= 10^9，但值域大小 m = r - l + 1 <= 75，因此将动态规划的状态转移写成矩阵乘法，利用矩阵快速幂在 O(m^3 log n) 时间内求解。
// 2. 共定义 2m 个状态：前 m 个状态 [0..m-1] 表示以值 y 结尾且最后一步下降（down[y]），后 m 个状态 [m..2m-1] 表示以值 y 结尾且最后一步上升（up[y]）。
// 3. 构造 2m x 2m 转移矩阵 trans：up[x] 可转移到 down[y]（y < x），down[x] 可转移到 up[y]（y > x）；计算 trans^(n-1) 乘以全 1 初始向量，所有分量之和对 10^9 + 7 取模即为答案。
//
// 【图示推演】
// 示例: n = 3, l = 4, r = 5 (m = 2, 状态: down[0], down[1], up[0], up[1])
//   转移矩阵 trans (4x4): up[1]->down[0] (trans[0][3]=1), down[0]->up[1] (trans[3][0]=1)
//   初始向量 init = [1, 1, 1, 1]^T
//   trans^2 * init = [1, 0, 0, 1]^T -> 总和 = 1 + 0 + 0 + 1 = 2
//
// 【复杂度分析】
// 时间复杂度：O(m^3 log n)，其中 m = r - l + 1，矩阵维度为 2m x 2m。
// 空间复杂度：O(m^2)，用于存储转移矩阵与结果矩阵。
// ============================================================================
// clang-format on

class Solution {
    private static final long MOD = 1_000_000_007L;

    public int zigZagArrays(int n, int l, int r) {
        int m = r - l + 1;
        int size = 2 * m;

        long[][] trans = new long[size][size];
        for (int x = 0; x < m; x++) {
            for (int y = 0; y < x; y++) {
                // 上一步上升到 x，下一步可下降到任意 y < x
                trans[y][m + x] = 1;
            }
        }

        // down[x] -> up[y] where y > x
        for (int x = 0; x < m; x++) {
            for (int y = x + 1; y < m; y++) {
                // 上一步下降到 x，下一步可上升到任意 y > x
                trans[m + y][x] = 1;
            }
        }

        // 利用矩阵快速幂计算转移矩阵的 n - 1 次方
        long[][] power = matrixPow(trans, n - 1);

        long[] init = new long[size];
        for (int i = 0; i < m; i++) {
            init[i] = 1;
            init[m + i] = 1;
        }

        long[] result = multiply(power, init);

        long ans = 0;
        for (long v : result) {
            ans = (ans + v) % MOD;
        }

        return (int) ans;
    }

    private long[] multiply(long[][] mat, long[] vec) {
        int n = mat.length;
        long[] res = new long[n];

        for (int i = 0; i < n; i++) {
            long sum = 0;
            for (int j = 0; j < n; j++) {
                sum = (sum + mat[i][j] * vec[j]) % MOD;
            }
            res[i] = sum;
        }

        return res;
    }

    private long[][] matrixPow(long[][] mat, long exp) {
        int n = mat.length;

        long[][] res = new long[n][n];
        for (int i = 0; i < n; i++) {
            res[i][i] = 1;
        }

        while (exp > 0) {
            if ((exp & 1) == 1) {
                res = multiply(res, mat);
            }

            mat = multiply(mat, mat);
            exp >>= 1;
        }

        return res;
    }

    private long[][] multiply(long[][] a, long[][] b) {
        int n = a.length;
        long[][] res = new long[n][n];

        for (int i = 0; i < n; i++) {
            for (int k = 0; k < n; k++) {
                if (a[i][k] == 0) continue;

                long aik = a[i][k];

                for (int j = 0; j < n; j++) {
                    if (b[k][j] == 0) continue;

                    res[i][j] = (res[i][j] + aik * b[k][j]) % MOD;
                }
            }
        }

        return res;
    }
}
