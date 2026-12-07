// clang-format off
// ============================================================================
// 893. 特殊等价字符串组 - 方法一：奇偶位排序签名
//
// 【题目描述】
// 给你一个字符串数组 words。
//
// 一步操作中，你可以交换字符串 words[i] 的任意两个偶数下标对应的字符或任意两个奇数下标对应的字符。
//
// 对两个字符串 words[i] 和 words[j] 而言，如果经过任意次数的操作，words[i] == words[j] ，那么这两个字符串是 特殊等价 的。
//
// - 例如，words[i] = "zzxy" 和 words[j] = "xyzz" 是一对 特殊等价 字符串，因为可以按 "zzxy" -> "xzzy" -> "xyzz" 的操作路径使 words[i] == words[j] 。
//
// 现在规定，words 的 一组特殊等价字符串 就是 words 的一个同时满足下述条件的非空子集：
//
// - 该组中的每一对字符串都是 特殊等价 的
//
// - 该组字符串已经涵盖了该类别中的所有特殊等价字符串，容量达到理论上的最大值（也就是说，如果一个字符串不在该组中，那么这个字符串就 不会 与该组内任何字符串特殊等价）
//
// 返回 words 中 特殊等价字符串组 的数量。
//
// 示例 1：
//
// 输入：words = ["abcd","cdab","cbad","xyzz","zzxy","zzyx"]
// 输出：3
// 解释：
// 其中一组为 ["abcd", "cdab", "cbad"]，因为它们是成对的特殊等价字符串，且没有其他字符串与这些字符串特殊等价。
// 另外两组分别是 ["xyzz", "zzxy"] 和 ["zzyx"]。特别需要注意的是，"zzxy" 不与 "zzyx" 特殊等价。
//
// 示例 2：
//
// 输入：words = ["abc","acb","bac","bca","cab","cba"]
// 输出：3
// 解释：3 组 ["abc","cba"]，["acb","bca"]，["bac","cab"]
//
// 提示：
//
// - 1 <= words.length <= 1000
//
// - 1 <= words[i].length <= 20
//
// - 所有 words[i] 都只由小写字母组成。
//
// - 所有 words[i] 都具有相同的长度。
//
// 【算法思路】
// 由于允许任意交换偶数下标上的字符或任意交换奇数下标上的字符，两个字符串特殊等价当且仅当它们的偶数位字符多重集相同，且奇数位字符多重集也相同。
// 因此可以将每个单词拆分为奇数位子串与偶数位子串，分别按字典序排序后再拼接成一个唯一规范签名。
// 把所有单词的规范签名放入哈希集合去重，最终集合的大小即为特殊等价字符串组的数量。
//
// 【图示推演】
// 以 words = [「abcd」, 「cdab」, 「cbad」, 「xyzz」, 「zzxy」, 「zzyx」] 为例：
// 「abcd」 -> 偶位(a,c)排序=「ac」, 奇位(b,d)排序=「bd」 -> 签名相同组1
// 「cdab」 -> 偶位(c,a)排序=「ac」, 奇位(d,b)排序=「bd」 -> 同组1
// 「cbad」 -> 偶位(c,a)排序=「ac」, 奇位(b,d)排序=「bd」 -> 同组1
// 「xyzz」与「zzxy」-> 偶位{x,z}, 奇位{y,z} -> 同组2；「zzyx」-> 偶位{z,y}, 奇位{z,x} -> 组3
// 去重后共有 3 个不同签名，返回 3。
//
// 【复杂度分析】
// 时间复杂度 O(n * m log m)，空间复杂度 O(n * m)，其中 n 为单词总数、m 为单个单词长度。
// ============================================================================
// clang-format on

class Solution {
    public int numSpecialEquivGroups(String[] words) {
        Set<String> s = new HashSet<>();
        for (String word : words) {
            // 将单词转化为奇偶位分别排序后的规范签名并去重
            s.add(convert(word));
        }
        return s.size();
    }

    private String convert(String word) {
        List<Character> a = new ArrayList<>();
        List<Character> b = new ArrayList<>();
        for (int i = 0; i < word.length(); ++i) {
            char ch = word.charAt(i);
            // 按奇偶下标将字符分入两个列表 a（偶位）和 b（奇位）
            if (i % 2 == 0) {
                a.add(ch);
            } else {
                b.add(ch);
            }
        }
        // 分别对偶位与奇位字符排序后再拼接为签名串
        Collections.sort(a);
        Collections.sort(b);
        StringBuilder sb = new StringBuilder();
        for (char c : a) {
            sb.append(c);
        }
        for (char c : b) {
            sb.append(c);
        }
        return sb.toString();
    }
}