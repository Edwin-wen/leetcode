// ============================================================================
// 1880. 检查某单词是否等于两单词之和 - 方法一：字符串转数字
//
// 【题目描述】
// 字母的 字母值 取决于字母在字母表中的位置，从 0 开始 计数。即，'a' -> 0、'b' -> 1、'c' -> 2，以此类推。
//
// 对某个由小写字母组成的字符串 s 而言，其 数值 就等于将 s 中每个字母的 字母值 按顺序 连接 并 转换 成对应整数。
//
// - 例如，s = "acb" ，依次连接每个字母的字母值可以得到 "021" ，转换为整数得到 21 。
//
// 给你三个字符串 firstWord、secondWord 和 targetWord ，每个字符串都由从 'a' 到 'j' （含 'a' 和 'j' ）的小写英文字母组成。
//
// 如果 firstWord 和 secondWord 的 数值之和 等于 targetWord 的数值，返回 true ；否则，返回 false 。
//
// 示例 1：
//
// 输入：firstWord = "acb", secondWord = "cba", targetWord = "cdb"
// 输出：true
// 解释：
// firstWord 的数值为 "acb" -> "021" -> 21
// secondWord 的数值为 "cba" -> "210" -> 210
// targetWord 的数值为 "cdb" -> "231" -> 231
// 由于 21 + 210 == 231 ，返回 true
//
// 示例 2：
//
// 输入：firstWord = "aaa", secondWord = "a", targetWord = "aab"
// 输出：false
// 解释：
// firstWord 的数值为 "aaa" -> "000" -> 0
// secondWord 的数值为 "a" -> "0" -> 0
// targetWord 的数值为 "aab" -> "001" -> 1
// 由于 0 + 0 != 1 ，返回 false
//
// 示例 3：
//
// 输入：firstWord = "aaa", secondWord = "a", targetWord = "aaaa"
// 输出：true
// 解释：
// firstWord 的数值为 "aaa" -> "000" -> 0
// secondWord 的数值为 "a" -> "0" -> 0
// targetWord 的数值为 "aaaa" -> "0000" -> 0
// 由于 0 + 0 == 0 ，返回 true
//
// 提示：
//
// - 1 <= firstWord.length, secondWord.length, targetWord.length <= 8
//
// - firstWord、secondWord 和 targetWord 仅由从 'a' 到 'j' （含 'a' 和 'j' ）的小写英文字母组成。
//
// 【算法思路】
// 将每个字母 c 映射为数字 c - 'a'，按十进制权值从左到右累加 ans = ans * 10 + (c - 'a') 即可得到单词对应的整数值。
// 分别求出三个单词的数值，判断 f(firstWord) + f(secondWord) == f(targetWord) 即可。
//
// 【图示推演】
// 示例: firstWord=「acb」, secondWord=「cba」, targetWord=「cdb」
// 「acb」 -> 0*100 + 2*10 + 1 = 21
// 「cba」 -> 2*100 + 1*10 + 0 = 210
// 「cdb」 -> 2*100 + 3*10 + 1 = 231, 21 + 210 == 231 -> true
//
// 【复杂度分析】
// 时间复杂度：O(L)，空间复杂度：O(1)，其中 L 为三个字符串的总长度。
// ============================================================================

/**
 * @param {string} firstWord
 * @param {string} secondWord
 * @param {string} targetWord
 * @return {boolean}
 */
var isSumEqual = function (firstWord, secondWord, targetWord) {
    // 定义将单词转换为对应整数的辅助函数
    const f = s => {
        let ans = 0;
        for (const c of s) {
            // 字符 ASCII 码减去 97('a') 得到数字并按十进制累加
            ans = ans * 10 + c.charCodeAt(0) - 97;
        }
        return ans;
    };
    // 判断两单词数值之和是否等于目标单词
    return f(firstWord) + f(secondWord) == f(targetWord);
};
