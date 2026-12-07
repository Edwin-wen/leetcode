// clang-format off
// ============================================================================
// 1220. 统计元音字母序列的数目 - 方法二：矩阵快速幂
// 【题目描述】
// 给你一个整数 n，请你帮忙统计一下我们可以按下述规则形成多少个长度为 n 的字符串：
//
// - 字符串中的每个字符都应当是小写元音字母（'a', 'e', 'i', 'o', 'u'）
//
// - 每个元音 'a' 后面都只能跟着 'e'
//
// - 每个元音 'e' 后面只能跟着 'a' 或者是 'i'
//
// - 每个元音 'i' 后面 不能 再跟着另一个 'i'
//
// - 每个元音 'o' 后面只能跟着 'i' 或者是 'u'
//
// - 每个元音 'u' 后面只能跟着 'a'
//
// 由于答案可能会很大，所以请你返回 模 10^9 + 7 之后的结果。
//
// 示例 1：
//
// 输入：n = 1
// 输出：5
// 解释：所有可能的字符串分别是："a", "e", "i" , "o" 和 "u"。
//
// 示例 2：
//
// 输入：n = 2
// 输出：10
// 解释：所有可能的字符串分别是："ae", "ea", "ei", "ia", "ie", "io", "iu", "oi", "ou" 和 "ua"。
//
// 示例 3：
//
// 输入：n = 5
// 输出：68
//
// 提示：
//
// - 1 <= n <= 2 * 10^4
//
// 【算法思路】
// 1. 5 种元音结尾的计数递推是常系数线性变换，可写成行向量乘 5x5 转移矩阵 a 的形式：f_n = f_1 * a^(n-1)，其中 f_1 = [1, 1, 1, 1, 1]。
// 2. 使用矩阵快速幂在 O(log n) 次矩阵乘法内求出 f_1 * a^(n-1)，最后对结果向量 5 个分量求和并取模 10^9 + 7。
// 【图示推演】
// 初始行向量 res = [1, 1, 1, 1, 1], 5x5 转移矩阵 a 描述合法后继边
// 计算 res * a^(n-1): 按 n - 1 的二进制位平方倍增 a 并在低位为 1 时累乘进 res
// 最终返回 sum(res[0]) % (10^9 + 7)
// 【复杂度分析】
// 时间复杂度：O(C^3 log n)，C = 5；空间复杂度：O(C^2)。
// ============================================================================
// clang-format on

class Solution {
public:
    int countVowelPermutation(int n) {
        // 构造 5x5 元音后继转移矩阵 a
        vector<vector<ll>> a = {
            {0, 1, 0, 0, 0},
            {1, 0, 1, 0, 0},
            {1, 1, 0, 1, 1},
            {0, 0, 1, 0, 1},
            {1, 0, 0, 0, 0}};
        vector<vector<ll>> res = pow(a, n - 1);
        return accumulate(res[0].begin(), res[0].end(), 0LL) % mod;
    }

private:
    using ll = long long;
    const int mod = 1e9 + 7;

    vector<vector<ll>> mul(vector<vector<ll>>& a, vector<vector<ll>>& b) {
        int m = a.size(), n = b[0].size();
        vector<vector<ll>> c(m, vector<ll>(n));
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                for (int k = 0; k < b.size(); ++k) {
                    // 矩阵乘法并在每步累加后取模防止溢出
                    c[i][j] = (c[i][j] + a[i][k] * b[k][j]) % mod;
                }
            }
        }
        return c;
    }

    vector<vector<ll>> pow(vector<vector<ll>>& a, int n) {
        vector<vector<ll>> res;
        res.push_back({1, 1, 1, 1, 1});
        while (n) {
            // 快速幂：n 当前二进制位为 1 时将矩阵 a 乘入结果向量
            if (n & 1) {
                res = mul(res, a);
            }
            a = mul(a, a);
            n >>= 1;
        }
        return res;
    }
};