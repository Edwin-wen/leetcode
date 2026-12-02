// ============================================================================
// 28. 找出字符串中第一个匹配项的下标 - 方法一：遍历
//
// 【算法思路】
// 枚举文本串 haystack 中所有长度足以容纳模式串 needle 的起始下标 i（0 <= i <= n - m）。
// 对于每个起点 i，依次比对长度为 m 的子串 haystack[i..i+m) 是否与 needle 完全相同。
// 由于只需返回第一次出现的下标，一旦在某个起点完全匹配就立刻返回 i；若全部起点均失配则返回 -1。
//
// 【图示推演】
// haystack = 「sadbutsad」 (n=9), needle = 「sad」 (m=3)
//   i = 0: [s a d] b u t s a d   与 「sad」 逐位相等 -> 立即返回 0
// 若 haystack = 「leetcode」, needle = 「leeto」:
//   i = 0: 「leet」 == 「leet」, 但 haystack[4]=「c」 != 「o」 -> 失配, i 右移
//   ... 枚举至 i = 3 仍全部失配 -> 返回 -1
//
// 【复杂度分析】
// 时间复杂度：O((n - m) * m)，最坏情况下每个起始位置需比较 m 个字符。
// 空间复杂度：O(1)（部分语言截取子串生成临时对象时额外空间为 O(m)）。
// ============================================================================

/**
 * @param {string} haystack
 * @param {string} needle
 * @return {number}
 */
var strStr = function (haystack, needle) {
    const slen = haystack.length;
    const plen = needle.length;
    // 两串等长时只需直接判等，无需进入滑动比较
    if (slen == plen) {
        return haystack == needle ? 0 : -1;
    }
    // 枚举每一个合法起始下标 i
    for (let i = 0; i <= slen - plen; i++) {
        let j;
        for (j = 0; j < plen; j++) {
            // 出现字符失配时提前跳出内层比对
            if (haystack[i + j] != needle[j]) {
                break;
            }
        }
        // 内层循环完整走完 plen 步即表示匹配成功
        if (j == plen) return i;
    }
    return -1;
};
