// ============================================================================
// 859. 亲密字符串 - 方法一：字符统计与差异计数
// 【题目描述】
// 给你两个字符串 s 和 goal ，只要我们可以通过交换 s 中的两个字母得到与 goal 相等的结果，就返回 true ；否则返回 false 。
//
// 交换字母的定义是：取两个下标 i 和 j （下标从 0 开始）且满足 i != j ，接着交换 s[i] 和 s[j] 处的字符。
//
// - 例如，在 "abcd" 中交换下标 0 和下标 2 的元素可以生成 "cbad" 。
//
// 示例 1：
//
// 输入：s = "ab", goal = "ba"
// 输出：true
// 解释：你可以交换 s[0] = 'a' 和 s[1] = 'b' 生成 "ba"，此时 s 和 goal 相等。
//
// 示例 2：
//
// 输入：s = "ab", goal = "ab"
// 输出：false
// 解释：你只能交换 s[0] = 'a' 和 s[1] = 'b' 生成 "ba"，此时 s 和 goal 不相等。
//
// 示例 3：
//
// 输入：s = "aa", goal = "aa"
// 输出：true
// 解释：你可以交换 s[0] = 'a' 和 s[1] = 'a' 生成 "aa"，此时 s 和 goal 相等。
//
// 提示：
//
// - 1 <= s.length, goal.length <= 2 * 10^4
//
// - s 和 goal 由小写英文字母组成
//
// 【算法思路】
// 两字符串长度必须相同且各字母出现频次完全一致，否则无论怎样交换 s 中的字符都无法变成 goal。
// 在频次相等的前提下统计对应下标字符不同的位置个数 diff：
// 1）若 diff == 2，交换这两处字符即可使两串完全相等；2）若 diff == 0，只有当字符串中存在至少一个出现次数大于 1 的字母时，才可交换两个相同字符保持串不变。
//
// 【图示推演】
// 示例 A: s = 「ab」, goal = 「ba」 ─> 频次相同, diff = 2 ─> 交换 0,1 得 「ba」 ─> true
// 示例 B: s = 「ab」, goal = 「ab」 ─> 频次相同, diff = 0, 最大频次=1 ─> 无法交换 ─> false
// 示例 C: s = 「aa」, goal = 「aa」 ─> 频次相同, diff = 0, 「a」 频次=2>1 ─> true
//
// 【复杂度分析】
// 时间复杂度：O(n + C)，n 为字符串长度，C = 26 为字符集大小。
// 空间复杂度：O(C)，用于记录两个字符串的字母频次数组。
// ============================================================================

function buddyStrings(s: string, goal: string): boolean {
    const m = s.length;
    const n = goal.length;
    if (m != n) {
        return false;
    }
    const cnt1 = new Array(26).fill(0);
    const cnt2 = new Array(26).fill(0);
    let diff = 0;
    for (let i = 0; i < n; ++i) {
        // 累加两串字符计数并统计不相等的下标个数 diff
        cnt1[s.charCodeAt(i) - 'a'.charCodeAt(0)]++;
        cnt2[goal.charCodeAt(i) - 'a'.charCodeAt(0)]++;
        if (s[i] != goal[i]) {
            ++diff;
        }
    }
    for (let i = 0; i < 26; ++i) {
        // 字符频次只要有一位不等即返回 false
        if (cnt1[i] != cnt2[i]) {
            return false;
        }
    }
    // 检查 diff == 2 或 diff == 0 时是否存在重复字母
    return diff == 2 || (diff == 0 && cnt1.some(v => v > 1));
}
