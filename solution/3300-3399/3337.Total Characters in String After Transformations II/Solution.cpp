// clang-format off
// ============================================================================
// 3337. 字符串转换后的长度 II - 方法一：矩阵快速幂加速递推
// 【题目描述】
// 给你一个由小写英文字母组成的字符串 s，一个整数 t 表示要执行的 转换 次数，以及一个长度为 26 的数组 nums。每次 转换 需要根据以下规则替换字符串 s 中的每个字符：
//
// - 将 s[i] 替换为字母表中后续的 nums[s[i] - 'a'] 个连续字符。例如，如果 s[i] = 'a' 且 nums[0] = 3，则字符 'a' 转换为它后面的 3 个连续字符，结果为 "bcd"。
//
// - 如果转换超过了 'z'，则 回绕 到字母表的开头。例如，如果 s[i] = 'y' 且 nums[24] = 3，则字符 'y' 转换为它后面的 3 个连续字符，结果为 "zab"。
//
// 返回 恰好 执行 t 次转换后得到的字符串的 长度。
//
// 由于答案可能非常大，返回其对 10^9 + 7 取余的结果。
//
// 示例 1：
//
// 输入： s = "abcyy", t = 2, nums = [1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,2]
//
// 输出： 7
//
// 解释：
//
// -
//
// 第一次转换 (t = 1)
//
// - 'a' 变为 'b' 因为 nums[0] == 1
//
// - 'b' 变为 'c' 因为 nums[1] == 1
//
// - 'c' 变为 'd' 因为 nums[2] == 1
//
// - 'y' 变为 'z' 因为 nums[24] == 1
//
// - 'y' 变为 'z' 因为 nums[24] == 1
//
// - 第一次转换后的字符串为: "bcdzz"
//
// -
//
// 第二次转换 (t = 2)
//
// - 'b' 变为 'c' 因为 nums[1] == 1
//
// - 'c' 变为 'd' 因为 nums[2] == 1
//
// - 'd' 变为 'e' 因为 nums[3] == 1
//
// - 'z' 变为 'ab' 因为 nums[25] == 2
//
// - 'z' 变为 'ab' 因为 nums[25] == 2
//
// - 第二次转换后的字符串为: "cdeabab"
//
// -
//
// 字符串最终长度： 字符串为 "cdeabab"，长度为 7 个字符。
//
// 示例 2：
//
// 输入： s = "azbk", t = 1, nums = [2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2]
//
// 输出： 8
//
// 解释：
//
// -
//
// 第一次转换 (t = 1)
//
// - 'a' 变为 'bc' 因为 nums[0] == 2
//
// - 'z' 变为 'ab' 因为 nums[25] == 2
//
// - 'b' 变为 'cd' 因为 nums[1] == 2
//
// - 'k' 变为 'lm' 因为 nums[10] == 2
//
// - 第一次转换后的字符串为: "bcabcdlm"
//
// -
//
// 字符串最终长度： 字符串为 "bcabcdlm"，长度为 8 个字符。
//
// 提示：
//
// - 1 <= s.length <= 10^5
//
// - s 仅由小写英文字母组成。
//
// - 1 <= t <= 10^9
//
// - nums.length == 26
//
// - 1 <= nums[i] <= 25
//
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
