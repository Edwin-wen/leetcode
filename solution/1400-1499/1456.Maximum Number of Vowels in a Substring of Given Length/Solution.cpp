// clang-format off
// ============================================================================
// 1456. 定长子串中元音的最大数目 - 方法一：定长滑动窗口
// 【算法思路】
// 先统计前 k 个字符中的元音个数 cnt 作为初始窗口答案 ans。
// 随后窗口每次右移一位：加入 s[i]（若为元音则 cnt 加 1），移出 s[i - k]（若为元音则 cnt 减 1），并用 cnt 更新最大值 ans。
// 【图示推演】
// s = 「abciiidef」, k = 3
// 初始窗口 「abc」: cnt = 1, ans = 1
// 滑入 'i' 滑出 'a' -> 「bci」: cnt = 1
// 滑入 'i' 滑出 'b' -> 「cii」: cnt = 2, ans = 2
// 滑入 'i' 滑出 'c' -> 「iii」: cnt = 3, ans = 3 -> 最终返回 3
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(1)，其中 n 为字符串长度。
// ============================================================================
// clang-format on

class Solution {
public:
    int maxVowels(string s, int k) {
        auto isVowel = [](char c) {
            return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
        };
        // 统计初始长度为 k 的窗口内元音数量
        int cnt = count_if(s.begin(), s.begin() + k, isVowel);
        int ans = cnt;
        for (int i = k; i < s.size(); ++i) {
            // 窗口右移一位：加上新入窗字符贡献，减去移出窗口字符贡献
            cnt += isVowel(s[i]) - isVowel(s[i - k]);
            ans = max(ans, cnt);
        }
        return ans;
    }
};