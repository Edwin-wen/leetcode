// clang-format off
// ============================================================================
// 3337. 字符串转换后的长度 II - 方法一：矩阵快速幂加速递推
// 【算法思路】
// 每次转换将字母 i 替换为字母表后继连续 nums[i] 个字母（超过 'z' 回绕到 'a'），由于 t 高达 10^9，无法逐轮递推。
// 构造 26 x 26 转移矩阵 M：若字母 i 转换后包含字母 j，则令 M[i][j] = 1（即 j = (i + 1..nums[i]) mod 26）。
// 设初始字符频次行向量为 cnt，则 t 次转换后的频次向量为 cnt * M^t，使用矩阵快速幂在 O(26^3 log t) 时间内求得 M^t，再求和取模即可。
// 【图示推演】
// 示例：s = 「abcyy」, t = 2, nums = [1,...,1,2]
// 初始行向量 cnt：[a:1, b:1, c:1, ..., y:2, z:0]
// 转移矩阵 M：第 0..24 行将 i 映射到 i+1；第 25 行(z)将 25 映射到 0(a) 和 1(b)
// 快速幂计算 M^2 后左乘 cnt，得 [a:2, b:2, c:1, d:1, e:1]，总和 = 7
// 【复杂度分析】
// 时间复杂度：O(n + |Sigma|^3 * log t)，其中 |Sigma| = 26，统计初值 O(n)，矩阵快速幂 O(26^3 log t)。
// 空间复杂度：O(|Sigma|^2)，存储 26 x 26 转移矩阵与结果矩阵。
// ============================================================================
// clang-format on

class Solution {
    private final int mod = (int) 1e9 + 7;

    public int lengthAfterTransformations(String s, int t, List<Integer> nums) {
        final int m = 26;

        int[] cnt = new int[m];
        for (char c : s.toCharArray()) {
            cnt[c - 'a']++;
        }

        int[][] matrix = new int[m][m];
        for (int i = 0; i < m; i++) {
            int num = nums.get(i);
            for (int j = 1; j <= num; j++) {
                // 构建 26x26 转移矩阵：字母 i 映射到其后 nums[i] 个循环字母
                matrix[i][(i + j) % m] = 1;
            }
        }

        // 矩阵快速幂计算转移矩阵的 t 次幂
        int[][] factor = matpow(matrix, t, m);
        // 初始频次向量与 M^t 相乘得到最终各字母频次
        int[] result = vectorMatrixMultiply(cnt, factor);
        int ans = 0;
        for (int val : result) {
            ans = (ans + val) % mod;
        }
        return ans;
    }

    private int[][] matmul(int[][] a, int[][] b) {
        int n = a.length;
        int p = b.length;
        int q = b[0].length;
        int[][] res = new int[n][q];
        for (int i = 0; i < n; i++) {
            for (int k = 0; k < p; k++) {
                if (a[i][k] == 0) continue;
                for (int j = 0; j < q; j++) {
                    // 矩阵乘法核心累加并取模
                    res[i][j] = (int) ((res[i][j] + 1L * a[i][k] * b[k][j]) % mod);
                }
            }
        }
        return res;
    }

    private int[][] matpow(int[][] mat, int power, int m) {
        int[][] res = new int[m][m];
        for (int i = 0; i < m; i++) {
            res[i][i] = 1;
        }
        while (power > 0) {
            if ((power & 1) != 0) {
                // 快速幂当前二进制位为 1 时累乘到结果矩阵
                res = matmul(res, mat);
            }
            mat = matmul(mat, mat);
            power >>= 1;
        }
        return res;
    }

    private int[] vectorMatrixMultiply(int[] vector, int[][] matrix) {
        int n = matrix.length;
        int[] result = new int[n];
        for (int i = 0; i < n; i++) {
            long sum = 0;
            for (int j = 0; j < n; j++) {
                sum = (sum + 1L * vector[j] * matrix[j][i]) % mod;
            }
            result[i] = (int) sum;
        }
        return result;
    }
}
