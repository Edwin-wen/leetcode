// clang-format off
// ============================================================================
// 1554. 只有一个不同字符的字符串 - 方法一：哈希集合 + 通配符模式
// 【题目描述】
// 给定一个字符串列表 dict ，其中所有字符串的长度都相同。
//
// 当存在两个字符串在相同索引处只有一个字符不同时，返回 true ，否则返回 false 。
//
// 示例 1：
//
// 输入：dict = ["abcd","acbd", "aacd"]
// 输出：true
// 解释：字符串 "abcd" 和 "aacd" 只在索引 1 处有一个不同的字符。
//
// 示例 2：
//
// 输入：dict = ["ab","cd","yz"]
// 输出：false
//
// 示例 3：
//
// 输入：dict = ["abcd","cccc","abyd","abab"]
// 输出：true
//
// 提示：
//
// - dict 中的字符数小于或等于 10^5 。
//
// - dict[i].length == dict[j].length
//
// - dict[i] 是互不相同的。
//
// - dict[i] 只包含小写英文字母。
//
// 【算法思路】
// 1. 若两个等长字符串恰好只有一个位置不同，则将该位置替换为通配符「*」后得到的模式串必相同。
// 2. 遍历每个单词的每个下标 i，构造把第 i 位替换为「*」的模式串 t。
// 3. 若 t 已存在于哈希集合中，说明此前有另一单词仅在第 i 位与之不同，返回 true；否则加入集合。
// 【图示推演】
// 以 dict = [「abcd」, 「acbd」, 「aacd」] 为例：
//   「abcd」-> 生成 *bcd, a*cd, ab*d, abc* 加入集合
//   「acbd」-> 生成 *cbd, a*bd, ac*d, acb*，均未命中，加入集合
//   「aacd」-> 生成 *acd 未命中；生成 a*cd 命中集合！返回 true
// 【复杂度分析】
// 时间复杂度：O(n * m^2)，空间复杂度：O(n * m^2)，其中 n 为单词数，m 为单词长度。
// ============================================================================
// clang-format on

class Solution {
    public boolean differByOne(String[] dict) {
        Set<String> s = new HashSet<>();
        for (String word : dict) {
            for (int i = 0; i < word.length(); ++i) {
                // 将当前下标字符替换为 * 构造模式串
                String t = word.substring(0, i) + "*" + word.substring(i + 1);
                // 若集合中已有相同模式串，直接返回 true
                if (s.contains(t)) {
                    return true;
                }
                s.add(t);
            }
        }
        return false;
    }
}