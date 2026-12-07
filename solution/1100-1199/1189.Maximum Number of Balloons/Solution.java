// clang-format off
// ============================================================================
// 1189. 「气球」的最大数量 - 方法一：计数
// 【题目描述】
// 给你一个字符串 text，你需要使用 text 中的字母来拼凑尽可能多的单词 "balloon"（气球）。
//
// 字符串 text 中的每个字母最多只能被使用一次。请你返回最多可以拼凑出多少个单词 "balloon"。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：text = "nlaebolko"
// 输出：1
//
// 示例 2：
//
// [图示见题面]
//
// 输入：text = "loonbalxballpoon"
// 输出：2
//
// 示例 3：
//
// 输入：text = "leetcode"
// 输出：0
//
// 提示：
//
// - 1 <= text.length <= 10^4
//
// - text 全部由小写英文字母组成
//
// 注意：本题与 2287. 重排字符形成目标字符串 相同。
//
// 【算法思路】
// 1. 目标单词 balloon 由 b(1)、a(1)、l(2)、o(2)、n(1) 五种字母组成，每个字母最多使用一次。
// 2. 统计 text 中各字母的出现频次，将 l 与 o 的频次整除 2（右移 1 位），再取 b、a、l、o、n 五者可用份数的最小值即为答案。
// 【图示推演】
// text = 「loonbalxballpoon」
// 频次统计: b=2, a=2, l=4, o=4, n=2
// l、o 折半: l -> 4/2 = 2, o -> 4/2 = 2
// 取最小值: min(b:2, a:2, l:2, o:2, n:2) = 2
// 【复杂度分析】
// 时间复杂度：O(n)，n 为字符串 text 的长度；空间复杂度：O(C)，C = 26（或 5）。
// ============================================================================
// clang-format on

class Solution {
    public int maxNumberOfBalloons(String text) {
        // 统计 26 个小写字母的出现次数
        int[] cnt = new int[26];
        for (int i = 0; i < text.length(); ++i) {
            ++cnt[text.charAt(i) - 'a'];
        }
        // l 与 o 需求量为 2，将频次折半
        cnt['l' - 'a'] >>= 1;
        cnt['o' - 'a'] >>= 1;
        int ans = 1 << 30;
        for (char c : "balon".toCharArray()) {
            // 取 b、a、l、o、n 五个字母可用份数的最小值
            ans = Math.min(ans, cnt[c - 'a']);
        }
        return ans;
    }
}