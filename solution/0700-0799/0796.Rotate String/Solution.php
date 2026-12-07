// ============================================================================
// 796. 旋转字符串 - 方法一：双倍拼接子串匹配
// 【题目描述】
// 给定两个字符串, s 和 goal。如果在若干次旋转操作之后，s 能变成 goal ，那么返回 true 。
//
// s 的 旋转操作 就是将 s 最左边的字符移动到最右边。
//
// - 例如, 若 s = 'abcde'，在旋转一次之后结果就是'bcdea' 。
//
// 示例 1：
//
// 输入： s = "abcde", goal = "cdeab"
//
// 输出： true
//
// 解释：
//
// 将 s 向左旋转 2 个位置，即可将 "ab" 移动到字符串末尾，得到 "cdeab"，与 goal 相等。
//
// 示例 2：
//
// 输入： s = "abcde", goal = "abced"
//
// 输出： false
//
// 解释：
//
// 无论对 s 进行多少次旋转，都无法得到 "abced"。由于字符的相对顺序不同，因此 goal 不是 s 的旋转结果。
//
// 提示:
//
// - 1 <= s.length, goal.length <= 100
//
// - s 和 goal 由小写英文字母组成
//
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
