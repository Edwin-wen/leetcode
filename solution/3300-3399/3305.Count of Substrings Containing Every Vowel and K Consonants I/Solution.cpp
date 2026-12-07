// clang-format off
// ============================================================================
// 3305. 元音辅音字符串计数 I - 方法一：问题转换 + 滑动窗口
// 【算法思路】
// 「恰好包含 k 个辅音且 5 种元音齐全」的子串数难以直接单调滑窗，可转化为「至少包含 k 个辅音且 5 种元音齐全」的子串数 f(k) 减去「至少包含 k + 1 个辅音且 5 种元音齐全」的子串数 f(k + 1)。
// 计算 f(k) 时用哈希表 cnt 维护窗口内元音频次、x 维护辅音个数：右端扩张后，只要 x >= k 且 len(cnt) == 5 就不断右移左边界 l 直至不满足，此时以 [0, l-1] 为起点的 l 个子串均满足条件，累加 ans += l。
// 【图示推演】
// word = 「ieaouqqieaouqq」, k = 1
// f(1): 统计所有含 5 元音且辅音 >= 1 的子串总数
// f(2): 统计所有含 5 元音且辅音 >= 2 的子串总数
// 恰好含 1 个辅音的合法子串数 = f(1) - f(2) = 3
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n = len(word)，两次滑动窗口均为线性。
// 空间复杂度：O(1)，哈希表最多存储 5 个元音字母。
// ============================================================================
// clang-format on

class Solution {
public:
    int countOfSubstrings(string word, int k) {
        // f(k) 统计含全部 5 种元音且至少含 k 个辅音的子串数
        auto f = [&](int k) -> int {
            int ans = 0;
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
                // 窗口满足条件时不断收缩左边界 l，直至恰好不再满足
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
                // 左端点在 [0, l-1] 的 l 个子串均满足条件
                ans += l;
            }
            return ans;
        };

        // 恰好 k 个辅音 = 至少 k 个辅音 - 至少 k+1 个辅音
        return f(k) - f(k + 1);
    }
};
