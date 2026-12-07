// clang-format off
// ============================================================================
// 2135. 统计追加字母可以获得的单词数 - 方法一：哈希表 + 位运算
// 【题目描述】
// 给你两个下标从 0 开始的字符串数组 startWords 和 targetWords 。每个字符串都仅由 小写英文字母 组成。
//
// 对于 targetWords 中的每个字符串，检查是否能够从 startWords 中选出一个字符串，执行一次 转换操作 ，得到的结果与当前 targetWords 字符串相等。
//
// 转换操作 如下面两步所述：
//
// - 追加 任何 不存在 于当前字符串的任一小写字母到当前字符串的末尾。
//
// - 例如，如果字符串为 "abc" ，那么字母 'd'、'e' 或 'y' 都可以加到该字符串末尾，但 'a' 就不行。如果追加的是 'd' ，那么结果字符串为 "abcd" 。
//
// - 重排 新字符串中的字母，可以按 任意 顺序重新排布字母。
//
// - 例如，"abcd" 可以重排为 "acbd"、"bacd"、"cbda"，以此类推。注意，它也可以重排为 "abcd" 自身。
//
// 找出 targetWords 中有多少字符串能够由 startWords 中的 任一 字符串执行上述转换操作获得。返回 targetWords 中这类 字符串的数目 。
//
// 注意：你仅能验证 targetWords 中的字符串是否可以由 startWords 中的某个字符串经执行操作获得。startWords 中的字符串在这一过程中 不 发生实际变更。
//
// 示例 1：
//
// 输入：startWords = ["ant","act","tack"], targetWords = ["tack","act","acti"]
// 输出：2
// 解释：
// - 为了形成 targetWords[0] = "tack" ，可以选用 startWords[1] = "act" ，追加字母 'k' ，并重排 "actk" 为 "tack" 。
// - startWords 中不存在可以用于获得 targetWords[1] = "act" 的字符串。
// 注意 "act" 确实存在于 startWords ，但是 必须 在重排前给这个字符串追加一个字母。
// - 为了形成 targetWords[2] = "acti" ，可以选用 startWords[1] = "act" ，追加字母 'i' ，并重排 "acti" 为 "acti" 自身。
//
// 示例 2：
//
// 输入：startWords = ["ab","a"], targetWords = ["abc","abcd"]
// 输出：1
// 解释：
// - 为了形成 targetWords[0] = "abc" ，可以选用 startWords[0] = "ab" ，追加字母 'c' ，并重排为 "abc" 。
// - startWords 中不存在可以用于获得 targetWords[1] = "abcd" 的字符串。
//
// 提示：
//
// - 1 <= startWords.length, targetWords.length <= 5 * 10^4
//
// - 1 <= startWords[i].length, targetWords[j].length <= 26
//
// - startWords 和 targetWords 中的每个字符串都仅由小写英文字母组成
//
// - 在 startWords 或 targetWords 的任一字符串中，每个字母至多出现一次
//
// 【算法思路】
// 每个单词仅包含互不相同的小写字母，且转换操作允许任意重排，因此只需关心单词包含的字母集合，可用一个 26 位二进制掩码表示。
// 先将 startWords 中所有单词的掩码存入哈希集合 s；再对 targetWords 中的每个单词计算掩码 x，枚举删除其中的每一个字母（即异或对应比特位），若结果在 s 中则说明可由 startWords 转换得到。
// 【图示推演】
// 以 startWords = [「ant」, 「act」, 「tack」], targetWords = [「tack」, 「act」, 「acti」] 为例：
//   start 掩码集合 s = {mask(ant), mask(act), mask(tack)}
//   「tack」 删去 k -> mask(tac) == mask(act) 在 s 中 -> 计数 +1
//   「act」  删任一字母均不在 s 中 -> 不计数
//   「acti」 删去 i -> mask(act) 在 s 中 -> 计数 +1，最终返回 2
// 【复杂度分析】
// 时间复杂度：O((n + m) * |Σ|)，空间复杂度：O(n)，其中 n、m 分别为 startWords 和 targetWords 的长度，|Σ| = 26。
// ============================================================================
// clang-format on

class Solution {
    public int wordCount(String[] startWords, String[] targetWords) {
        Set<Integer> s = new HashSet<>();
        for (var w : startWords) {
            int x = 0;
            for (var c : w.toCharArray()) {
                // 将 startWords 中的每个单词压缩为 26 位字母掩码
                x |= 1 << (c - 'a');
            }
            s.add(x);
        }
        int ans = 0;
        for (var w : targetWords) {
            int x = 0;
            for (var c : w.toCharArray()) {
                // 计算目标单词的 26 位字母掩码 x
                x |= 1 << (c - 'a');
            }
            for (var c : w.toCharArray()) {
                // 枚举删去目标单词中的一个字母，检查剩余掩码是否在集合 s 中
                if (s.contains(x ^ (1 << (c - 'a')))) {
                    ++ans;
                    break;
                }
            }
        }
        return ans;
    }
}