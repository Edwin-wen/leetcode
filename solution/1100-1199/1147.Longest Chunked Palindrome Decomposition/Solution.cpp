// clang-format off
// ============================================================================
// 1147. 段式回文 - 方法一：贪心 + 双指针
// 【题目描述】
// 你会得到一个字符串 text 。你应该把它分成 k 个子字符串 (subtext1, subtext2，…， subtextk) ，要求满足:
//
// - subtext_i_ 是 非空 字符串
//
// - 所有子字符串的连接等于 text ( 即subtext_1 + subtext_2 + ... + subtext_k == text )
//
// - 对于所有 i 的有效值( 即 1 <= i <= k ) ，subtext_i == subtext_k - i + 1 均成立
//
// 返回k可能最大值。
//
// 示例 1：
//
// 输入：text = "ghiabcdefhelloadamhelloabcdefghi"
// 输出：7
// 解释：我们可以把字符串拆分成 "(ghi)(abcdef)(hello)(adam)(hello)(abcdef)(ghi)"。
//
// 示例 2：
//
// 输入：text = "merchant"
// 输出：1
// 解释：我们可以把字符串拆分成 "(merchant)"。
//
// 示例 3：
//
// 输入：text = "antaprezatepzapreanta"
// 输出：11
// 解释：我们可以把字符串拆分成 "(a)(nt)(a)(pre)(za)(tep)(za)(pre)(a)(nt)(a)"。
//
// 提示：
//
// - 1 <= text.length <= 1000
//
// - text 仅由小写英文字符组成
//
// 【算法思路】
// 为使段式回文的段数最多，贪心策略是从剩余字符串 [i..j] 的两端出发，寻找长度 k 最短且不重叠的相等前后缀（text[i..i+k-1] == text[j-k+1..j]）。
// 一旦找到最短相等前后缀，立即切分并将答案加 2，同时收缩区间 i += k、j -= k；若找不到任何不重叠的相等前后缀，则剩余整段只能作为 1 段，答案加 1 并结束。
// 【图示推演】
// 示例：text = 「ghiabcdefhelloadamhelloabcdefghi」
// 切出最短相等前后缀 「ghi」    -> ans=2, 剩余 「abcdefhelloadamhelloabcdef」
// 切出最短相等前后缀 「abcdef」 -> ans=4, 剩余 「helloadamhello」
// 切出最短相等前后缀 「hello」  -> ans=6, 剩余 「adam」
// 「adam」 无法再切 -> 整体计 1 段 -> ans=7
// 【复杂度分析】
// 时间复杂度：O(n^2)，其中 n 为字符串长度，每次比较子串耗时 O(k)。
// 空间复杂度：O(1)（不切片直接双指针比较时）或 O(n)（使用切片比较时）。
// ============================================================================
// clang-format on

class Solution {
public:
    int longestDecomposition(string text) {
        int ans = 0;
        // 逐字符比较从 i 和 j 开始的长度为 k 的两个子串是否相等
        auto check = [&](int i, int j, int k) -> bool {
            while (k--) {
                if (text[i++] != text[j++]) {
                    return false;
                }
            }
            return true;
        };
        for (int i = 0, j = text.size() - 1; i <= j;) {
            bool ok = false;
            for (int k = 1; i + k - 1 < j - k + 1; ++k) {
                // 贪心切出最短的不重叠相等前后缀，段数加 2 并收缩双指针
                if (check(i, j - k + 1, k)) {
                    ans += 2;
                    i += k;
                    j -= k;
                    ok = true;
                    break;
                }
            }
            // 无法切分出相等前后缀，剩余部分整体作为 1 段
            if (!ok) {
                ans += 1;
                break;
            }
        }
        return ans;
    }
};