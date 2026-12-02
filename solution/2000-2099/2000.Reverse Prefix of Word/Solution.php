// ============================================================================
// 2000. 反转单词前缀 - 方法一：模拟
// 【算法思路】
// 从左到右查找字符 ch 在 word 中第一次出现的下标 i；若未找到则直接返回原字符串。
// 若找到下标 i，则将区间 [0, i] 内的前缀字符反转，并保持下标 i+1 及之后的后缀不变。
// 【图示推演】
// 以 word = 「abcdefd」, ch = 「d」 为例：
//   查找首次出现位置：i = 3 (word[3] = 「d」)
//   反转前缀 [0..3]：「abcd」 ==> 「dcba」
//   拼接后缀 [4..6]：「dcba」 + 「efd」 ==> 「dcbaefd」
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为字符串 word 的长度。
// 空间复杂度：O(n)（C++ 原地反转为 O(1)，其余不可变字符串语言为 O(n)）。
// ============================================================================

class Solution {
    /**
     * @param String $word
     * @param String $ch
     * @return String
     */
    function reversePrefix($word, $ch) {
        $len = strlen($word);
        $rs = '';
        for ($i = 0; $i < $len; $i++) {
            // 逐字符累积前缀，直至首次遇到目标字符 ch
            $rs = $rs . $word[$i];
            if ($word[$i] == $ch) {
                break;
            }
        }
        // 若遍历完整串仍未遇到 ch，则直接返回原串
        if (strlen($rs) == $len && $rs[$len - 1] != $ch) {
            return $word;
        }
        // 反转已累积的前缀并拼接剩余后缀
        $rs = strrev($rs);
        $rs = $rs . substr($word, strlen($rs));
        return $rs;
    }
}
