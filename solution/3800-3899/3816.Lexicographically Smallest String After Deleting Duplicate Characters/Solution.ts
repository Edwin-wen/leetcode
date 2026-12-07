// ============================================================================
// 3816. 删除重复字符后的字典序最小字符串 - 方法一：单调栈
// 【算法思路】
// 题目允许删除任意出现至少两次的字符的一次出现，等价于每种字符至少保留一次，求能得到的字典序最小子序列。
// 先统计每个字符在 s 中的总出现次数 cnt；从左到右遍历字符 c，维护单调栈 stk：只要栈顶字符大于 c 且其剩余计数 cnt[top] > 1，就弹出栈顶并将计数减一。
// 遍历完成后，若栈尾字符的剩余计数仍大于 1（说明该字符在栈中重复且删去末尾可使串更短、字典序更小），继续弹出栈尾直到栈顶计数为 1。
// 【图示推演】
// 示例：s = 「aaccb」，初始 cnt = {'a':2, 'c':2, 'b':1}
//   读 'a': stk=[a]
//   读 'a': stk=[a, a]
//   读 'c': stk=[a, a, c]
//   读 'c': stk=[a, a, c, c]
//   读 'b': 栈顶 'c'>'b' 且 cnt['c']=2>1 -> 弹出 'c' (cnt['c']=1)；再次栈顶 'c' 计数为 1 停止 -> 压入 'b' 得 [a, a, c, b]
//   收尾检查：栈顶 'b' 的 cnt['b']=1 -> 结束，返回 「aacb」
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为字符串 s 的长度。
// ============================================================================

function lexSmallestAfterDeletion(s: string): string {
    const cnt: number[] = new Array(26).fill(0);
    const n = s.length;
    const a = 'a'.charCodeAt(0);
    for (let i = 0; i < n; ++i) {
        // 统计每个字母的初始出现次数
        ++cnt[s.charCodeAt(i) - a];
    }
    const stk: string[] = [];
    for (let i = 0; i < n; ++i) {
        const c = s[i];
        // 当栈顶字符大于当前字符且仍有余量时弹出栈顶
        while (
            stk.length > 0 &&
            stk[stk.length - 1] > c &&
            cnt[stk[stk.length - 1].charCodeAt(0) - a] > 1
        ) {
            --cnt[stk.pop()!.charCodeAt(0) - a];
        }
        stk.push(c);
    }
    // 移除末尾计数大于 1 的多余重复字符
    while (cnt[stk[stk.length - 1].charCodeAt(0) - a] > 1) {
        --cnt[stk.pop()!.charCodeAt(0) - a];
    }
    return stk.join('');
}
