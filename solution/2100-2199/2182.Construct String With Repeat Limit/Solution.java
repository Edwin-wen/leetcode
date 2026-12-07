// clang-format off
// ============================================================================
// 2182. 构造限制重复的字符串 - 方法一：贪心 + 双指针
// 【题目描述】
// 给你一个字符串 s 和一个整数 repeatLimit ，用 s 中的字符构造一个新字符串 repeatLimitedString ，使任何字母 连续 出现的次数都不超过 repeatLimit 次。你不必使用 s 中的全部字符。
//
// 返回 字典序最大的 repeatLimitedString 。
//
// 如果在字符串 a 和 b 不同的第一个位置，字符串 a 中的字母在字母表中出现时间比字符串 b 对应的字母晚，则认为字符串 a 比字符串 b 字典序更大 。如果字符串中前 min(a.length, b.length) 个字符都相同，那么较长的字符串字典序更大。
//
// 示例 1：
//
// 输入：s = "cczazcc", repeatLimit = 3
// 输出："zzcccac"
// 解释：使用 s 中的所有字符来构造 repeatLimitedString "zzcccac"。
// 字母 'a' 连续出现至多 1 次。
// 字母 'c' 连续出现至多 3 次。
// 字母 'z' 连续出现至多 2 次。
// 因此，没有字母连续出现超过 repeatLimit 次，字符串是一个有效的 repeatLimitedString 。
// 该字符串是字典序最大的 repeatLimitedString ，所以返回 "zzcccac" 。
// 注意，尽管 "zzcccca" 字典序更大，但字母 'c' 连续出现超过 3 次，所以它不是一个有效的 repeatLimitedString 。
//
// 示例 2：
//
// 输入：s = "aababab", repeatLimit = 2
// 输出："bbabaa"
// 解释：
// 使用 s 中的一些字符来构造 repeatLimitedString "bbabaa"。
// 字母 'a' 连续出现至多 2 次。
// 字母 'b' 连续出现至多 2 次。
// 因此，没有字母连续出现超过 repeatLimit 次，字符串是一个有效的 repeatLimitedString 。
// 该字符串是字典序最大的 repeatLimitedString ，所以返回 "bbabaa" 。
// 注意，尽管 "bbabaaa" 字典序更大，但字母 'a' 连续出现超过 2 次，所以它不是一个有效的 repeatLimitedString 。
//
// 提示：
//
// - 1 <= repeatLimit <= s.length <= 10^5
//
// - s 由小写英文字母组成
//
// 【算法思路】
// 为使构造出的字符串字典序最大，应优先放置当前剩余的最大字母。先用长度为 26 的数组 cnt 统计每个小写字母的出现次数。
// 从大到小枚举字母 i（z 到 a），每次最多连续放置 min(cnt[i], repeatLimit) 个字母 i；若放置后 cnt[i] 仍大于 0，则用单调左移的指针 j 找到严格小于 i 且仍有剩余的最大字母，插入 1 个字母 j 作为分隔，随后继续放置字母 i，直到无法分隔或 cnt[i] 用完。
// 【图示推演】
// 以 s = 「cczazcc」, repeatLimit = 3 为例：
// 统计频次：cnt[a]=1, cnt[c]=4, cnt[z]=2
// i=z(25): 放置 min(2,3)=2 个 z -> ans=「zz」, cnt[z]=0
// i=c(2):  放置 min(4,3)=3 个 c -> ans=「zzccc」, cnt[c]=1 > 0
//          寻找 j<2 且 cnt[j]>0 -> j=a(0)，插入 1 个 a -> ans=「zzccca」, cnt[a]=0
//          继续放 c: 放置 min(1,3)=1 个 c -> ans=「zzcccac」, cnt[c]=0
// 【复杂度分析】
// 时间复杂度：O(n + |Σ|)，其中 n 为字符串长度，|Σ|=26，指针 i、j 均单调左移。
// 空间复杂度：O(|Σ|)，仅需长度为 26 的计数数组（不计结果字符串空间）。
// ============================================================================
// clang-format on

class Solution {
    public String repeatLimitedString(String s, int repeatLimit) {
        // 统计字符串 s 中每个字母的出现频次
        int[] cnt = new int[26];
        for (int i = 0; i < s.length(); ++i) {
            ++cnt[s.charAt(i) - 'a'];
        }
        StringBuilder ans = new StringBuilder();
        // 从大到小枚举字母 i，双指针 j 指向严格更小的可用字母
        for (int i = 25, j = 24; i >= 0; --i) {
            j = Math.min(j, i - 1);
            while (true) {
                // 贪心追加最多 repeatLimit 个当前最大字母 i
                for (int k = Math.min(cnt[i], repeatLimit); k > 0; --k) {
                    ans.append((char) ('a' + i));
                    --cnt[i];
                }
                if (cnt[i] == 0) {
                    break;
                }
                // 字母 i 仍有剩余时，左移 j 寻找最大的可用分隔字母
                while (j >= 0 && cnt[j] == 0) {
                    --j;
                }
                if (j < 0) {
                    break;
                }
                // 插入 1 个分隔字母 j 并扣减其计数
                ans.append((char) ('a' + j));
                --cnt[j];
            }
        }
        return ans.toString();
    }
}