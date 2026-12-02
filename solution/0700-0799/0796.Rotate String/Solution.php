// ============================================================================
// 796. 旋转字符串 - 方法一：双倍拼接子串匹配
// 【算法思路】
// 若 goal 可由 s 经若干次循环左移得到，则两者长度必然相等，且 s + s 包含了 s 的所有可能旋转结果。
// 因此只需判断 s 与 goal 长度相等，且 goal 是 s + s 的子串（等价地，s 是 goal + goal 的子串）。
// 【图示推演】
// 以 s = 「abcde」, goal = 「cdeab」 为例：
//   长度检查: len(s) == len(goal) == 5
//   拼接双倍串: s + s = 「abcdeabcde」
//   子串匹配: 「ab[cdeab]cde」 包含 「cdeab」 -> 返回 true。
// 【复杂度分析】
// 时间复杂度：O(n) 或 O(n^2)（取决于底层子串查找算法，n 为字符串长度）。
// 空间复杂度：O(n)，用于构造拼接后的双倍字符串。
// ============================================================================

class Solution {
    /**
     * @param String $s
     * @param String $goal
     * @return Boolean
     */
    // 检查两串长度相等
    function rotateString($s, $goal) {
        // 判断 goal 是否为 s+s 的子串
        return strlen($goal) === strlen($s) && strpos($s . $s, $goal) !== false;
    }
}
