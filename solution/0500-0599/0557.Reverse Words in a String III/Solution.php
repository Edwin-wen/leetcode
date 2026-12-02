// ============================================================================
// 557. 反转字符串中的单词 III - 方法一：按空格分割逐词反转
//
// 【算法思路】
// 题目要求保持句子中单词的顺序和空格不变，仅将每个单词内部的字符顺序反转。
// 由于输入字符串不含首尾空格且单词间仅由单个空格分隔，先按空格将字符串切分为单词序列；
// 随后对每个单词独立执行字符串反转操作，最后再以单个空格作为分隔符拼接回完整字符串即可。
//
// 【图示推演】
// 示例：s = 「Let's take LeetCode contest」
// 按空格分割：[「Let's」, 「take」, 「LeetCode」, 「contest」]
// 逐词反转：[「s'teL」, 「ekat」, 「edoCteeL」, 「tsetnoc」]
// 空格拼接：「s'teL ekat edoCteeL tsetnoc」
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个字符在分割、反转与拼接中至多被线性处理常数次，n 为字符串长度。
// - 空间复杂度：O(n)，用于存放切分后的单词列表或拼接结果字符串。
// ============================================================================

class Solution {
    /**
     * @param String $s
     * @return String
     */
    function reverseWords($s) {
        // 使用 explode 按空格切分单词数组，并对每个词调用 strrev 反转
        $words = explode(' ', $s);
        foreach ($words as $i => $word) {
            $words[$i] = strrev($word);
        }
        // 用 implode 重新按空格合并
        return implode(' ', $words);
    }
}
