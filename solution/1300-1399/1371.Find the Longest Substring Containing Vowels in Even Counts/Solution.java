// clang-format off
// ============================================================================
// 1371. 每个元音包含偶数次的最长子字符串 - 方法一：前缀异或 + 数组或哈希表
// 【题目描述】
// 给你一个字符串 s ，请你返回满足以下条件的最长子字符串的长度：每个元音字母，即 'a'，'e'，'i'，'o'，'u' ，在子字符串中都恰好出现了偶数次。
//
// 示例 1：
//
// 输入：s = "eleetminicoworoep"
// 输出：13
// 解释：最长子字符串是 "leetminicowor" ，它包含 e，i，o 各 2 个，以及 0 个 a，u 。
//
// 示例 2：
//
// 输入：s = "leetcodeisgreat"
// 输出：5
// 解释：最长子字符串是 "leetc" ，其中包含 2 个 e 。
//
// 示例 3：
//
// 输入：s = "bcbcbc"
// 输出：6
// 解释：这个示例中，字符串 "bcbcbc" 本身就是最长的，因为所有的元音 a，e，i，o，u 都出现了 0 次。
//
// 提示：
//
// - 1 <= s.length <= 5 x 10^5
//
// - s 只包含小写英文字母。
//
// 【算法思路】
// 用 5 位二进制掩码 mask 表示当前前缀中 a、e、i、o、u 出现次数的奇偶性（0 为偶，1 为奇）。
// 两个前缀的 mask 相同当且仅当它们之间的子串各元音均出现偶数次。记录每种 mask 首次出现的位置 d[mask]，遍历时用当前下标与 d[mask] 之差更新最大长度。
// 【图示推演】
// s = 「leetcodeisgreat」
// i=0(空): mask=00000, d[0]=0
// i=2('e'): mask=00010, d[2]=2; i=3('e'): mask=00000 -> ans=3
// i=5('c'): mask=00000 -> ans=5 (「leetc」含 2 个 e)
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(1)（掩码状态共 32 种），其中 n 为字符串长度。
// ============================================================================
// clang-format on

class Solution {
    public int findTheLongestSubstring(String s) {
        String vowels = "aeiou";
        int[] d = new int[32];
        Arrays.fill(d, 1 << 29);
        d[0] = 0;
        int ans = 0, mask = 0;
        for (int i = 1; i <= s.length(); ++i) {
            char c = s.charAt(i - 1);
            for (int j = 0; j < 5; ++j) {
                if (c == vowels.charAt(j)) {
                    // 翻转当前元音对应的奇偶状态位
                    mask ^= 1 << j;
                    break;
                }
            }
            // 用当前位置与同状态首次出现位置之差更新答案
            ans = Math.max(ans, i - d[mask]);
            // 维护每种状态最早出现的位置
            d[mask] = Math.min(d[mask], i);
        }
        return ans;
    }
}
