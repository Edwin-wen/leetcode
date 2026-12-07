// clang-format off
// ============================================================================
// 3306. 元音辅音字符串计数 II - 方法一：问题转换 + 滑动窗口
// 【算法思路】
// 本题与 3305 题意相同，但 word 长度可达 2*10^5，答案可能超过 32 位整数范围，需使用 64 位整数存储计数。
// 同样将「恰好 k 个辅音」转化为 f(k) - f(k + 1)，其中 f(k) 用滑动窗口统计 5 种元音齐全且至少含 k 个辅音的子串数，线性时间完成。
// 【图示推演】
// f(k): 含 5 元音且辅音 >= k 的子串数
// 对每个右端点 r，收缩左边界 l 至恰好不满足条件，则 [0, l-1] 均合法，ans += l
// 最终答案 = f(k) - f(k + 1) (使用 64 位整数防溢出)
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n = len(word)。
// 空间复杂度：O(1)，哈希表大小不超过 5。
// ============================================================================
// clang-format on

class Solution {
public:
    long long countOfSubstrings(string word, int k) {
        // f(k) 使用 64 位整数统计含 5 元音且辅音 >= k 的子串数
        auto f = [&](int k) -> long long {
            long long ans = 0;
            int l = 0, x = 0;
            unordered_map<char, int> cnt;
            auto vowel = [&](char c) -> bool {
                return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
            };
            for (char c : word) {
                if (vowel(c)) {
                    cnt[c]++;
                } else {
                    ++x;
                }
                // 窗口满足条件时不断右移左边界 l 直至失效
                while (x >= k && cnt.size() == 5) {
                    char d = word[l++];
                    if (vowel(d)) {
                        if (--cnt[d] == 0) {
                            cnt.erase(d);
                        }
                    } else {
                        --x;
                    }
                }
                // 累加当前右端点对应的 l 个合法子串
                ans += l;
            }
            return ans;
        };

        // 差分求恰好 k 个辅音的子串总数
        return f(k) - f(k + 1);
    }
};
