// clang-format off
// ============================================================================
// 3167. 字符串的更好压缩 - 方法一：哈希表 + 双指针
//
// 【题目描述】
// 给定一个字符串 compressed 表示一个字符串的压缩版本。格式是一个字符后面加上其出现频率。例如 "a3b1a1c2" 是字符串 "aaabacc" 的一个压缩版本。
//
// 我们在以下条件下寻求 更好的压缩：
//
// - 每个字符在压缩版本中只应出现 一次。
//
// - 字符应按 字母顺序 排列。
//
// 返回 compressed 的更好压缩版本。
//
// 注意：在更好的压缩版本中，字母的顺序可能会改变，这是可以接受的。
//
// 示例 1：
//
// 输入：compressed = "a3c9b2c1"
//
// 输出："a3b2c10"
//
// 解释：
//
// 字符 "a" 和 "b" 在输入中只出现了一次，但 "c" 出现了两次，第一次长度为 9，另一次是长度为 1。
//
// 因此，在结果字符串中，它应当长度为 10。
//
// 示例 2：
//
// 输入：compressed = "c2b3a1"
//
// 输出："a1b3c2"
//
// 示例 3：
//
// 输入：compressed = "a2b4c1"
//
// 输出："a2b4c1"
//
// 提示：
//
// - 1 <= compressed.length <= 6 * 10^4
//
// - compressed 仅由小写英文字母和数字组成。
//
// - compressed 是有效的压缩，即，每个字符后面都有其出现频率。
//
// - 出现频率在 [1, 10^4] 之间并且没有前导 0。
//
// 【算法思路】
// 压缩串由若干「单个小写字母 + 十进制正整数频次」拼接而成。用双指针遍历字符串：指针 i 指向当前字母，指针 j 向后扫描并解析紧随其后的多位十进制数字 x，将 x 累加到该字母的总频次 cnt[c] 中，再令 i = j。
// 遍历结束后，按字母顺序 'a' 到 'z'（或有序映射/排序键）将所有出现过的字符及其合并后的总频次拼接输出。
//
// 【图示推演】
// 示例：compressed = 「a3c9b2c1」
//   双指针解析累加：
//     i=0 ('a'): x = 3 -> cnt['a'] = 3
//     i=2 ('c'): x = 9 -> cnt['c'] = 9
//     i=4 ('b'): x = 2 -> cnt['b'] = 2
//     i=6 ('c'): x = 1 -> cnt['c'] = 9 + 1 = 10
//   按字母序拼接：「a3b2c10」
//
// 【复杂度分析】
// 时间复杂度：O(n + |Σ| log |Σ|)，单次双指针扫描 O(n)，字母排序 O(|Σ| log |Σ|)，|Σ| = 26。
// 空间复杂度：O(|Σ|)，哈希表最多存储 26 个小写字母。
// ============================================================================
// clang-format on

class Solution {
    public String betterCompression(String compressed) {
        // 使用 TreeMap 按字母升序累加每个字符的频次
        Map<Character, Integer> cnt = new TreeMap<>();
        int i = 0;
        int n = compressed.length();
        while (i < n) {
            char c = compressed.charAt(i);
            int j = i + 1;
            int x = 0;
            // 解析当前字母后连续的数字子串
            while (j < n && Character.isDigit(compressed.charAt(j))) {
                x = x * 10 + (compressed.charAt(j) - '0');
                j++;
            }
            // 将解析出的频次累加到对应字母
            cnt.merge(c, x, Integer::sum);
            i = j;
        }
        StringBuilder ans = new StringBuilder();
        for (var e : cnt.entrySet()) {
            ans.append(e.getKey()).append(e.getValue());
        }
        return ans.toString();
    }
}