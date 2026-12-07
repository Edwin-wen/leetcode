// clang-format off
// ============================================================================
// 2531. 使字符串中不同字符的数目相等 - 方法一：频次统计 + 枚举字符对
// 【题目描述】
// 给你两个下标从 0 开始的字符串 word1 和 word2 。
//
// 一次 移动 由以下两个步骤组成：
//
// - 选中两个下标 i 和 j ，分别满足 0 <= i < word1.length 和 0 <= j < word2.length ，
//
// - 交换 word1[i] 和 word2[j] 。
//
// 如果可以通过 恰好一次 移动，使 word1 和 word2 中不同字符的数目相等，则返回 true ；否则，返回 false 。
//
// 示例 1：
//
// 输入：word1 = "ac", word2 = "b"
// 输出：false
// 解释：交换任何一组下标都会导致第一个字符串中有 2 个不同的字符，而在第二个字符串中只有 1 个不同字符。
//
// 示例 2：
//
// 输入：word1 = "abcc", word2 = "aab"
// 输出：true
// 解释：交换第一个字符串的下标 2 和第二个字符串的下标 0 。之后得到 word1 = "abac" 和 word2 = "cab" ，各有 3 个不同字符。
//
// 示例 3：
//
// 输入：word1 = "abcde", word2 = "fghij"
// 输出：true
// 解释：无论交换哪一组下标，两个字符串中都会有 5 个不同字符。
//
// 提示：
//
// - 1 <= word1.length, word2.length <= 10^5
//
// - word1 和 word2 仅由小写英文字母组成。
//
// 【算法思路】
// 交换两个字符串中各一个字符后，不同字符数目的变化只取决于被交换的两个字符种类及其在各自串中的频次，与具体下标无关。
// 先统计 word1 和 word2 的字符频次数组 cnt1、cnt2 及各自不同字符数 x、y。枚举 word1 中存在的字符 i 与 word2 中存在的字符 j：
// 1. 若 i == j：交换后两串字符集合不变，判断 x == y；
// 2. 若 i != j：word1 失去 i（若 cnt1[i]==1 则种类减 1）、得到 j（若 cnt1[j]==0 则种类加 1），word2 同理，判断变化后的种类数 a == b 即可。
// 【图示推演】
// 以 word1 = 「abcc」(x=3: a:1,b:1,c:2), word2 = 「aab」(y=2: a:2,b:1) 为例：
//   枚举 i='c' (cnt1[c]=2), j='a' (cnt2[a]=2)：
//   ├─ word1 变化：a = 3 - (2==1) + (1==0) = 3
//   └─ word2 变化：b = 2 - (2==1) + (0==0) = 3
//   a == b == 3 -> 返回 true。
// 【复杂度分析】
// 时间复杂度：O(m + n + |Σ|^2)，|Σ|=26；空间复杂度：O(|Σ|)。
// ============================================================================
// clang-format on

class Solution {
    public boolean isItPossible(String word1, String word2) {
        int[] cnt1 = new int[26];
        int[] cnt2 = new int[26];
        int x = 0, y = 0;
        for (int i = 0; i < word1.length(); ++i) {
            // 统计 word1 各字符频次及不同字符种类数 x
            if (++cnt1[word1.charAt(i) - 'a'] == 1) {
                ++x;
            }
        }
        for (int i = 0; i < word2.length(); ++i) {
            if (++cnt2[word2.charAt(i) - 'a'] == 1) {
                ++y;
            }
        }
        for (int i = 0; i < 26; ++i) {
            for (int j = 0; j < 26; ++j) {
                if (cnt1[i] > 0 && cnt2[j] > 0) {
                    // 交换相同字符时，两串不同字符数均不变
                    if (i == j) {
                        if (x == y) {
                            return true;
                        }
                    } else {
                        // 计算交换不同字符 i、j 后 word1 与 word2 的新种类数
                        int a = x - (cnt1[i] == 1 ? 1 : 0) + (cnt1[j] == 0 ? 1 : 0);
                        int b = y - (cnt2[j] == 1 ? 1 : 0) + (cnt2[i] == 0 ? 1 : 0);
                        if (a == b) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}