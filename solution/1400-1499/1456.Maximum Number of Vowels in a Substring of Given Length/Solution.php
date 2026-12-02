// ============================================================================
// 1456. 定长子串中元音的最大数目 - 方法一：定长滑动窗口
// 【算法思路】
// 先统计前 k 个字符中的元音个数 cnt 作为初始窗口答案 ans。
// 随后窗口每次右移一位：加入 s[i]（若为元音则 cnt 加 1），移出 s[i - k]（若为元音则 cnt 减 1），并用 cnt 更新最大值 ans。
// 【图示推演】
// s = 「abciiidef」, k = 3
// 初始窗口 「abc」: cnt = 1, ans = 1
// 滑入 'i' 滑出 'a' -> 「bci」: cnt = 1
// 滑入 'i' 滑出 'b' -> 「cii」: cnt = 2, ans = 2
// 滑入 'i' 滑出 'c' -> 「iii」: cnt = 3, ans = 3 -> 最终返回 3
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(1)，其中 n 为字符串长度。
// ============================================================================

class Solution {
    /**
     * @param String $s
     * @param Integer $k
     * @return Integer
     */
    function isVowel($c) {
        return $c === 'a' || $c === 'e' || $c === 'i' || $c === 'o' || $c === 'u';
    }
    function maxVowels($s, $k) {
        $cnt = 0;
        for ($i = 0; $i < $k; $i++) {
            // 统计初始长度为 k 的窗口中的元音数
            if ($this->isVowel($s[$i])) {
                $cnt++;
            }
        }
        $ans = $cnt;
        for ($j = $k; $j < strlen($s); $j++) {
            // 移出左端字符，若为元音则减 1
            if ($this->isVowel($s[$j - $k])) {
                $cnt--;
            }
            // 加入右端字符，若为元音则加 1 并更新答案
            if ($this->isVowel($s[$j])) {
                $cnt++;
            }
            $ans = max($ans, $cnt);
        }
        return $ans;
    }
}