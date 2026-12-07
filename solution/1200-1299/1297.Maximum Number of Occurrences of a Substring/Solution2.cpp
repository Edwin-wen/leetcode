// clang-format off
// ============================================================================
// 1297. 子串的最大出现次数 - 方法二：滑动窗口 + 字符串哈希
// 【题目描述】
// 给你一个字符串 s ，请你返回满足以下条件且出现次数最大的 任意 子串的出现次数：
//
// - 子串中不同字母的数目必须小于等于 maxLetters 。
//
// - 子串的长度必须大于等于 minSize 且小于等于 maxSize 。
//
// 示例 1：
//
// 输入：s = "aababcaab", maxLetters = 2, minSize = 3, maxSize = 4
// 输出：2
// 解释：子串 "aab" 在原字符串中出现了 2 次。
// 它满足所有的要求：2 个不同的字母，长度为 3 （在 minSize 和 maxSize 范围内）。
//
// 示例 2：
//
// 输入：s = "aaaa", maxLetters = 1, minSize = 3, maxSize = 3
// 输出：2
// 解释：子串 "aaa" 在原字符串中出现了 2 次，且它们有重叠部分。
//
// 示例 3：
//
// 输入：s = "aabcabcab", maxLetters = 2, minSize = 2, maxSize = 3
// 输出：3
//
// 示例 4：
//
// 输入：s = "abcde", maxLetters = 2, minSize = 3, maxSize = 3
// 输出：0
//
// 提示：
//
// - 1 <= s.length <= 10^5
//
// - 1 <= maxLetters <= 26
//
// - 1 <= minSize <= maxSize <= min(26, s.length)
//
// - s 只包含小写英文字母。
//
// 【算法思路】
// 利用定长滑动窗口维护长度为 minSize 的子串内各字符频次 freq 与不同字符种类数 k，避免每次重新扫描子串统计种类。
// 同时预处理字符串前缀哈希与幂次数组，在 O(1) 时间内求出合法窗口子串的整数哈希值作为键进行计数，将整体时间降至线性。
// 【图示推演】
// 示例: s = 「aababcaab」, maxLetters = 2, minSize = 3
// 预处理前缀哈希 h[i] 与幂次 p[i] (base=13331, mod=998244353)
// 窗口 [1..3]「aab」: k=2<=2 -> x=query(1,3) -> cnt[x]=1, ans=1 -> 移出 s[0]='a'
// 窗口 [4..6]「abc」: k=3>2  -> 不计入 -> 移出 s[3]='a'
// 窗口 [7..9]「aab」: k=2<=2 -> x=query(7,9) -> cnt[x]=2, ans=2
// 【复杂度分析】
// 时间复杂度：O(n)，预处理哈希与滑动窗口遍历均为线性时间。
// 空间复杂度：O(n)，用于存储前缀哈希、幂次数组及计数哈希表。
// ============================================================================
// clang-format on

class Hashing {
public:
    vector<long long> p, h;
    long long mod;

    Hashing(const string& word)
        : Hashing(word, 13331, 998244353) {}

    Hashing(const string& word, long long base, long long mod)
        : mod(mod) {
        int n = word.size();
        p.assign(n + 1, 1);
        h.assign(n + 1, 0);
        for (int i = 1; i <= n; i++) {
            // 预处理 base 的幂次数组与字符串前缀哈希
            p[i] = p[i - 1] * base % mod;
            h[i] = (h[i - 1] * base + word[i - 1]) % mod;
        }
    }

    long long query(int l, int r) {
        // O(1) 计算闭区间 [l, r] 对应子串的哈希值
        return (h[r] - h[l - 1] * p[r - l + 1] % mod + mod) % mod;
    }
};

class Solution {
public:
    int maxFreq(string s, int maxLetters, int minSize, int maxSize) {
        int n = s.size();
        Hashing hashing(s);
        vector<int> freq(256, 0);
        int k = 0;
        int ans = 0;
        unordered_map<long long, int> cnt;

        for (int i = 1; i <= n; i++) {
            // 右端点字符入窗，首次出现时不同字符数 k 加一
            if (++freq[s[i - 1]] == 1) {
                k++;
            }

            if (i >= minSize) {
                if (k <= maxLetters) {
                    // 窗口长度达 minSize 且种类合法时用哈希值计数
                    long long x = hashing.query(i - minSize + 1, i);
                    ans = max(ans, ++cnt[x]);
                }
                int j = i - minSize;
                // 左端点字符出窗，频次归零时不同字符数 k 减一
                if (--freq[s[j]] == 0) {
                    k--;
                }
            }
        }

        return ans;
    }
};
