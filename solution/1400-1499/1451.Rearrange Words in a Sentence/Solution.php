// ============================================================================
// 1451. 重新排列句子中的单词 - 方法一：稳定排序
// 【算法思路】
// 将句子按空格拆分为单词列表，先把原句首单词首字母转为小写。
// 按单词长度升序进行稳定排序（保持等长单词的原相对顺序），再将新句首单词首字母大写并用空格拼接返回。
// 【图示推演】
// text = 「Leetcode is cool」
// 拆分并小写首词 -> [「leetcode」, 「is」, 「cool」]
// 按长度稳定排序 -> [「is」(2), 「cool」(4), 「leetcode」(8)]
// 首词首字母大写并拼接 -> 「Is cool leetcode」
// 【复杂度分析】
// 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为句子长度。
// ============================================================================

class Solution {
    /**
     * @param String $text
     * @return String
     */
    function arrangeWords($text) {
        // 将原句首字母转为小写并按空格切分单词
        $text = lcfirst($text);
        $arr = explode(' ', $text);
        for ($i = 0; $i < count($arr); $i++) {
            $hashtable[$i] = strlen($arr[$i]);
        }
        // 按单词长度对下标映射表排序
        asort($hashtable);
        $key = array_keys($hashtable);
        $rs = [];
        for ($j = 0; $j < count($key); $j++) {
            array_push($rs, $arr[$key[$j]]);
        }
        // 拼接单词并将句首字母转为大写
        return ucfirst(implode(' ', $rs));
    }
}
