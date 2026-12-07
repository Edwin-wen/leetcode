// clang-format off
// ============================================================================
// 3035. 回文字符串的最大数量 - 方法一：贪心 + 位运算
//
// 【算法思路】
// 由于任意两个字符串的字符都可以任意交换，所有字符可视为一个公共字符池。
// 构造一个长度为 L 的回文串，需要 floor(L / 2) 对相同字符（即 2 * floor(L / 2) 个成对字符），
// 若 L 为奇数，中间位置可放任意单个字符。因此我们只需统计总成对字符数 s：
// 用 26 位整数 mask 异或记录每个字母出现次数的奇偶性，总字符数减去 popcount(mask) 即为可用的成对字符总数。
// 贪心策略：将字符串按长度从小到大排序，优先满足较短的字符串，依次扣除 2 * floor(L / 2)，直到 s < 0。
//
// 【图示推演】
// 以 words = [「abbb」, 「ba」, 「aa」] 为例：
//   总字符数 s = 4 + 2 + 2 = 8，字母频次 a:4, b:4 -> mask = 0 (popcount = 0)
//   可用成对字符数 s = 8，按长度排序后长度序列为 [2, 2, 4]：
//     L=2 -> s = 8 - 2 = 6 >= 0, ans = 1
//     L=2 -> s = 6 - 2 = 4 >= 0, ans = 2
//     L=4 -> s = 4 - 4 = 0 >= 0, ans = 3
// 最终返回 3。
//
// 【复杂度分析】
// 时间复杂度：O(L + n log n)，其中 L 为所有字符串总长度，n 为字符串个数。
// 空间复杂度：O(log n)，排序所需的栈空间。
// ============================================================================
// clang-format on

class Solution {
public:
    int maxPalindromesAfterOperations(vector<string>& words) {
        int s = 0, mask = 0;
        for (const auto& w : words) {
            s += w.length();
            for (char c : w) {
                // 用异或位掩码记录每个小写字母出现次数的奇偶性
                mask ^= 1 << (c - 'a');
            }
        }
        // 总字符数减去奇数次字母个数，得到可用于配对的偶数字符总数
        s -= __builtin_popcount(mask);
        // 按字符串长度升序排序，贪心优先构造短回文串
        sort(words.begin(), words.end(), [](const string& a, const string& b) { return a.length() < b.length(); });
        int ans = 0;
        for (const auto& w : words) {
            // 扣除当前串所需的成对字符数 2 * floor(len / 2)
            s -= w.length() / 2 * 2;
            if (s < 0) {
                break;
            }
            ++ans;
        }
        return ans;
    }
};