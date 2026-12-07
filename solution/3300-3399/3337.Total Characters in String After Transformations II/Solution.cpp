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
public:
    static constexpr int MOD = 1e9 + 7;
    static constexpr int M = 26;

    using Matrix = vector<vector<int>>;

    Matrix matmul(const Matrix& a, const Matrix& b) {
        int n = a.size(), p = b.size(), q = b[0].size();
        Matrix res(n, vector<int>(q, 0));
        for (int i = 0; i < n; ++i) {
            for (int k = 0; k < p; ++k) {
                if (a[i][k]) {
                    for (int j = 0; j < q; ++j) {
                        // 矩阵乘法累加并取模，跳过 a[i][k] == 0 可减少无效计算
                        res[i][j] = (res[i][j] + 1LL * a[i][k] * b[k][j] % MOD) % MOD;
                    }
                }
            }
        }
        return res;
    }

    Matrix matpow(Matrix mat, int power) {
        Matrix res(M, vector<int>(M, 0));
        for (int i = 0; i < M; ++i) res[i][i] = 1;
        while (power) {
            // 二进制快速幂：当前位为 1 时将底数矩阵乘入结果
            if (power % 2) res = matmul(res, mat);
            mat = matmul(mat, mat);
            power /= 2;
        }
        return res;
    }

    int lengthAfterTransformations(string s, int t, vector<int>& nums) {
        vector<int> cnt(M, 0);
        for (char c : s) {
            cnt[c - 'a']++;
        }

        Matrix matrix(M, vector<int>(M, 0));
        for (int i = 0; i < M; ++i) {
            for (int j = 1; j <= nums[i]; ++j) {
                // 构建 26x26 转移矩阵：字母 i 映射到其后 nums[i] 个循环字母
                matrix[i][(i + j) % M] = 1;
            }
        }

        Matrix cntMat(1, vector<int>(M));
        for (int i = 0; i < M; ++i) cntMat[0][i] = cnt[i];

        Matrix factor = matpow(matrix, t);
        // 用初始频次行向量左乘转移矩阵的 t 次幂
        Matrix result = matmul(cntMat, factor);

        int ans = 0;
        for (int x : result[0]) {
            // 累加 t 次转换后各字母频次并取模
            ans = (ans + x) % MOD;
        }

        return ans;
    }
};
