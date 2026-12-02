// clang-format off
// ============================================================================
// 1297. 子串的最大出现次数 - 方法二：滑动窗口 + 字符串哈希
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
