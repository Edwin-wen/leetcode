// clang-format off
// ============================================================================
// 2514. 统计同位异构字符串数目 - 方法一：组合数学 + 乘法逆元
// 【算法思路】
// 字符串 s 按空格划分为若干独立单词，总方案数为各单词不同排列数的乘积（对 10^9 + 7 取模）。
// 对于长度为 L、各字符出现次数为 c_a..c_z 的单词，其不同排列数为 L! / (c_a! * c_b! * ... * c_z!)。
// 遍历每个单词的每个字符（1-based 下标 i）：将 i 累乘到分子 ans，将当前字符已出现次数 cnt[c] 累乘到分母 mul；最后利用费马小定理求 mul^(mod-2) % mod 作为模逆元，与 ans 相乘即可一次性得到结果。
// 【图示推演】
// 以 s = 「too hot」 为例：
//   单词 「too」：L=3, cnt[t]=1, cnt[o]=2 -> 分子 *= 1*2*3=6，分母 *= 1*1*2=2 -> 排列数 6/2=3
//   单词 「hot」：L=3, cnt[h]=1, cnt[o]=1, cnt[t]=1 -> 分子 *= 6，分母 *= 1 -> 排列数 6/1=6
//   总计：ans=36, mul=2 -> 36 * inv(2) % mod = 18。
// 【复杂度分析】
// 时间复杂度：O(n + log mod)，n 为字符串长度；空间复杂度：O(1)（字符计数数组固定 26）。
// ============================================================================
// clang-format on

class Solution {
public:
    const int mod = 1e9 + 7;

    int countAnagrams(string s) {
        stringstream ss(s);
        string w;
        long ans = 1, mul = 1;
        while (ss >> w) {
            int cnt[26] = {0};
            for (int i = 1; i <= w.size(); ++i) {
                int c = w[i - 1] - 'a';
                ++cnt[c];
                // 分子累乘当前单词长度阶乘的每一项 i
                ans = ans * i % mod;
                // 分母累乘重复字符出现次数的阶乘项 cnt[c]
                mul = mul * cnt[c] % mod;
            }
        }
        // 利用费马小定理求分母 mul 的模逆元并计算最终结果
        return ans * pow(mul, mod - 2) % mod;
    }

    long pow(long x, int n) {
        long res = 1L;
        for (; n; n /= 2) {
            if (n % 2) res = res * x % mod;
            x = x * x % mod;
        }
        return res;
    }
};