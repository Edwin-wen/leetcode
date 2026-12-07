// clang-format off
// ============================================================================
// 3556. 最大质数子字符串之和 - 方法一：枚举 + 哈希表
// 【算法思路】
// 字符串长度 n <= 10，所有连续子串最多只有 n(n+1)/2 <= 55 个。两层循环枚举起点 i 和终点 j，边扫描边通过 x = x * 10 + (s[j] - '0') 递推构造对应整数（自动忽略前导零）。
// 对每个构造出的整数 x 使用 O(sqrt(x)) 试除法判断是否为质数，若是则加入哈希集合 st 去重。
// 最后将集合中的不同质数升序排序，累加最大的至多 3 个质数之和并返回。
// 【图示推演】
// 以 s = 「12234」 为例：
// 1. 枚举所有子串并判质数去重：st = {2, 3, 23, 223, 1223}
// 2. 升序排序：[2, 3, 23, 223, 1223]
// 3. 取最大的 3 个求和：1223 + 223 + 23 = 1469
// 【复杂度分析】
// 时间复杂度：O(n^2 * sqrt(M))，其中 n <= 10 为字符串长度，M <= 10^n 为最大子串数值。
// 空间复杂度：O(n^2)，哈希集合最多存储 O(n^2) 个不同质数。
// ============================================================================
// clang-format on

class Solution {
public:
    long long sumOfLargestPrimes(string s) {
        unordered_set<long long> st;
        int n = s.size();

        for (int i = 0; i < n; ++i) {
            long long x = 0;
            for (int j = i; j < n; ++j) {
                // 递推构造子串 s[i..j] 对应的整数，自动忽略前导零
                x = x * 10 + (s[j] - '0');
                if (is_prime(x)) {
                    // 用哈希集合对质数去重
                    st.insert(x);
                }
            }
        }

        vector<long long> sorted(st.begin(), st.end());
        sort(sorted.begin(), sorted.end());

        long long ans = 0;
        int cnt = 0;
        // 累加排序后最大的至多 3 个不同质数
        for (int i = (int) sorted.size() - 1; i >= 0 && cnt < 3; --i, ++cnt) {
            ans += sorted[i];
        }
        return ans;
    }

private:
    bool is_prime(long long x) {
        if (x < 2) return false;
        // 试除法判断 x 是否为质数
        for (long long i = 2; i * i <= x; ++i) {
            if (x % i == 0) return false;
        }
        return true;
    }
};