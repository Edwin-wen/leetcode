// ============================================================================
// 1189. 「气球」的最大数量 - 方法一：计数
// 【算法思路】
// 1. 目标单词 balloon 由 b(1)、a(1)、l(2)、o(2)、n(1) 五种字母组成，每个字母最多使用一次。
// 2. 统计 text 中各字母的出现频次，将 l 与 o 的频次整除 2（右移 1 位），再取 b、a、l、o、n 五者可用份数的最小值即为答案。
// 【图示推演】
// text = 「loonbalxballpoon」
// 频次统计: b=2, a=2, l=4, o=4, n=2
// l、o 折半: l -> 4/2 = 2, o -> 4/2 = 2
// 取最小值: min(b:2, a:2, l:2, o:2, n:2) = 2
// 【复杂度分析】
// 时间复杂度：O(n)，n 为字符串 text 的长度；空间复杂度：O(C)，C = 26（或 5）。
//
// 【语言实现说明】
// 仅用 5 个独立变量分别统计 b、a、l、o、n 的频次，空间复杂度 O(1)。
// ============================================================================

class Solution {
    /**
     * @param String $text
     * @return Integer
     */
    function maxNumberOfBalloons($text) {
        // 分别统计 b、a、l、o、n 五个目标字母的频次
        $cnt1 = $cnt2 = $cnt3 = $cnt4 = $cnt5 = 0;
        for ($i = 0; $i < strlen($text); $i++) {
            if ($text[$i] == 'b') {
                $cnt1 += 1;
            } elseif ($text[$i] == 'a') {
                $cnt2 += 1;
            } elseif ($text[$i] == 'l') {
                $cnt3 += 1;
            } elseif ($text[$i] == 'o') {
                $cnt4 += 1;
            } elseif ($text[$i] == 'n') {
                $cnt5 += 1;
            }
        }
        // l 和 o 各需 2 个，向下取整折半
        $cnt3 = floor($cnt3 / 2);
        $cnt4 = floor($cnt4 / 2);
        // 返回五种字母可拼出份数的最小值
        return min($cnt1, $cnt2, $cnt3, $cnt4, $cnt5);
    }
}
