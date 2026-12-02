// ============================================================================
// 1880. 检查某单词是否等于两单词之和 - 方法一：字符串转数字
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
