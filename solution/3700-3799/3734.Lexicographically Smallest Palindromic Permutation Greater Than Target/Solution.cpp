// clang-format off
// ============================================================================
// 3734. 大于目标字符串的最小字典序回文排列 - 方法一：贪心构造
//
// 【算法思路】
// 先统计 s 中各字母频次：若奇数频次字母超过 1 个，则无法构成回文串，直接返回空串。
// 回文串由左半段（长度 halfLen = n / 2）与至多一个中心字母唯一决定。
// 先尽量让左半段匹配 target 的前 halfLen 个字符：若完全匹配且镜像后严格大于 target，直接返回。
// 否则从最长可匹配位置向前枚举分歧位 pos：在 pos 处放入严格大于 target[pos] 的最小可用字母，
// 剩余左半段字母按字典序升序填充，再镜像构造完整回文串，首个大于 target 的结果即为最优解。
//
// 【图示推演】
// 以 s = 「baba」, target = 「abba」 为例：freq = {a:2, b:2}, half = {a:1, b:1}, halfLen = 2：
// 1. 尝试完全匹配 targetHalf = 「ab」：可匹配，构造 「abba」，不严格大于 「abba」。
// 2. 从 pos = 1 向前枚举：targetHalf[1] = 'b'，无更大可用字母。
// 3. pos = 0：targetHalf[0] = 'a'，可选更大字母 'b'，剩余 'a' 升序填入得左半 「ba」，
//    镜像构造 「baab」 > 「abba」 -> 返回 「baab」。
//
// 【复杂度分析】
// 时间复杂度：O(n^2)（或 O(n * |Sigma|)），枚举分歧位并构造候选回文串。
// 空间复杂度：O(n)，用于存储候选字符串与字母频次数组。
// ============================================================================
// clang-format on

class Solution {
public:
    string buildPalindrome(string left, char middle, int n) {
        string right = left;
        reverse(right.begin(), right.end());
        if (n % 2 == 1) {
            return left + string(1, middle) + right;
        }
        return left + right;
    }

    string lexPalindromicPermutation(string s, string target) {
        int n = s.size();
        vector<int> freq(26, 0);
        for (char c : s) {
            freq[c - 'a']++;
        }

        int oddCount = 0;
        char middle = 0;
        for (int i = 0; i < 26; i++) {
            if (freq[i] % 2 == 1) {
                oddCount++;
                // 奇数频次字符超过 1 个时无法组成回文排列
                middle = char('a' + i);
            }
        }
        if (oddCount > 1) {
            return "";
        }

        vector<int> halfFreq(26, 0);
        for (int i = 0; i < 26; i++) {
            halfFreq[i] = freq[i] / 2;
        }

        int halfLen = n / 2;
        string targetHalf = target.substr(0, halfLen);
        vector<int> remaining = halfFreq;
        string prefix = "";
        int matched = 0;
        for (int i = 0; i < halfLen; i++) {
            int x = targetHalf[i] - 'a';
            if (remaining[x] == 0) {
                break;
            }
            prefix += targetHalf[i];
            remaining[x]--;
            // 先尝试让左半段尽可能匹配 target 的前缀
            matched++;
        }

        if (matched == halfLen) {
            string candidate = buildPalindrome(prefix, middle, n);
            // 若左半段完全匹配且镜像回文严格大于 target，直接返回
            if (candidate > target) {
                return candidate;
            }
        }

        int lastPosition = matched == halfLen ? halfLen - 1 : matched;
        // 从后往前枚举第一个严格大于 target 的分歧位置 pos
        for (int pos = lastPosition; pos >= 0; pos--) {
            vector<int> rem = halfFreq;
            bool validPrefix = true;
            for (int i = 0; i < pos; i++) {
                int x = targetHalf[i] - 'a';
                if (rem[x] == 0) {
                    validPrefix = false;
                    break;
                }
                rem[x]--;
            }
            if (!validPrefix) {
                continue;
            }

            int targetChar = targetHalf[pos] - 'a';
            for (int c = targetChar + 1; c < 26; c++) {
                if (rem[c] == 0) {
                    continue;
                }
                string left = targetHalf.substr(0, pos);
                // 在分歧位放入大于 target[pos] 的最小可用字符，剩余字符升序填充
                left += char('a' + c);
                rem[c]--;
                for (int x = 0; x < 26; x++) {
                    while (rem[x] > 0) {
                        left += char('a' + x);
                        rem[x]--;
                    }
                }
                string candidate = buildPalindrome(left, middle, n);
                if (candidate > target) {
                    return candidate;
                }
                rem = halfFreq;
                for (int i = 0; i < pos; i++) {
                    rem[targetHalf[i] - 'a']--;
                }
            }
        }

        return "";
    }
};
