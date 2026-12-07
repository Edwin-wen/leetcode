// ============================================================================
// 1081. 不同字符的最小子序列 - 方法一：贪心 + 单调栈
// 【题目描述】
// 返回 s 字典序最小的子序列，该子序列包含 s 的所有不同字符，且只包含一次。
//
// 示例 1：
//
// 输入：s = "bcabc"
// 输出："abc"
//
// 示例 2：
//
// 输入：s = "cbacdcbc"
// 输出："acdb"
//
// 提示：
//
// - 1 <= s.length <= 1000
//
// - s 由小写英文字母组成
//
// 注意：该题与 316 https://leetcode.cn/problems/remove-duplicate-letters/ 相同
//
// 【算法思路】
// 要使包含所有不同字符的子序列字典序最小，可以维护一个尽量单调递增的栈：遍历字符串 s，若当前字符 c 已在栈中则直接跳过。
// 若 c 不在栈中，只要栈顶字符大于 c 且栈顶字符在当前位置之后还会出现，就将栈顶弹出以腾出更小字典序的位置，随后将 c 入栈并标记已在栈中。
// 【图示推演】
// 以 s = 「bcabc」 为例，各字符最后下标 last = {a:2, b:3, c:4}：
//   i=0 「b」: 栈=[b]
//   i=1 「c」: 栈=[b, c]
//   i=2 「a」: c>a 且 last[c]=4>2 弹c; b>a 且 last[b]=3>2 弹b; 入a -> 栈=[a]
//   i=3 「b」: 入b -> 栈=[a, b]; i=4 「c」: 入c -> 栈=[a, b, c]
// 【复杂度分析】
// 时间复杂度：O(n)，每个字符最多入栈、出栈各一次；空间复杂度：O(|Σ|)，|Σ| = 26 为字符集大小。
//
// 【语言实现说明】
// 本实现使用整型位掩码 mask 记录字符是否在栈中。
// ============================================================================

function smallestSubsequence(s: string): string {
    const f = (c: string): number => c.charCodeAt(0) - 'a'.charCodeAt(0);
    const last: number[] = new Array(26).fill(0);
    for (const [i, c] of [...s].entries()) {
        // 记录每个字符最后一次出现的下标
        last[f(c)] = i;
    }
    const stk: string[] = [];
    let mask = 0;
    for (const [i, c] of [...s].entries()) {
        const x = f(c);
        // 通过位掩码判断当前字符是否已在栈中，已存在则跳过
        if ((mask >> x) & 1) {
            continue;
        }
        // 栈顶大于当前字符且后续还会出现时弹出并异或清除掩码位
        while (stk.length && stk[stk.length - 1] > c && last[f(stk[stk.length - 1])] > i) {
            mask ^= 1 << f(stk.pop()!);
        }
        stk.push(c);
        mask |= 1 << x;
    }
    return stk.join('');
}
