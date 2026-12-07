// clang-format off
// ============================================================================
// 3104. 查找最长的自包含子串 - 方法一：枚举
//
// 【算法思路】
// 1. 自包含子串中每个字符的全部出现都必须落在子串内，因此合法子串的左端点一定是某个字符第一次出现的位置（至多 26 个候选左端点）。
// 2. 预处理每个小写字母首次出现位置 first 和最后出现位置 last。
// 3. 枚举每个出现过的字符作为左端 i = first[k]，维护当前必须覆盖到的最右边界 mx = last[k]，向右扩展 j：若遇到某字符 first[s[j]] < i 则该左端无法合法，直接 break；否则更新 mx = max(mx, last[s[j]])，当 mx == j 且子串长度 < n 时更新最大长度。
//
// 【图示推演】
// 以 s = 「abacd」 为例（first: a=0,b=1,c=3,d=4；last: a=2,b=1,c=3,d=4）：
// 枚举左端 i = first['a'] = 0，初始 mx = 2：
// j=0('a'): mx=2；j=1('b'): a=1>=0, mx=2；j=2('a'): mx=2 == j -> 合法子串 「aba」 (len=3)
// j=3('c'): a=3>=0, mx=3 == j -> 合法子串 「abac」 (len=4 < 5) -> ans = 4
// j=4('d'): len=5 == n 不计入，最终返回 4。
//
// 【复杂度分析】
// 时间复杂度：O(n * |Σ|)，其中 n 为字符串长度，|Σ| = 26 为小写字母表大小。
// 空间复杂度：O(|Σ|)，用于存储 first 和 last 数组。
// ============================================================================
// clang-format on

class Solution {
public:
    int maxSubstringLength(string s) {
        vector<int> first(26, -1);
        vector<int> last(26);
        int n = s.length();
        // 预处理每个字符首次出现下标 first 与末次出现下标 last
        for (int i = 0; i < n; ++i) {
            int j = s[i] - 'a';
            if (first[j] == -1) {
                first[j] = i;
            }
            last[j] = i;
        }
        int ans = -1;
        for (int k = 0; k < 26; ++k) {
            int i = first[k];
            if (i == -1) {
                continue;
            }
            int mx = last[k];
            for (int j = i; j < n; ++j) {
                int a = first[s[j] - 'a'];
                int b = last[s[j] - 'a'];
                // 若当前字符在左端 i 之前出现过，则以 i 开头的子串不再可能自包含
                if (a < i) {
                    break;
                }
                mx = max(mx, b);
                // 当覆盖右边界 mx 恰好等于 j 且不是整个串时，更新最长长度
                if (mx == j && j - i + 1 < n) {
                    ans = max(ans, j - i + 1);
                }
            }
        }
        return ans;
    }
};