// ============================================================================
// 2434. 使用机器人打印字典序最小的字符串 - 方法一：贪心 + 栈
//
// 【算法思路】
// 机器人手中的字符串 t 相当于一个辅助栈：字符必须从 s 依次入栈，再从栈顶弹出写入纸上。
// 先统计 s 中每个小写字母的剩余频次 cnt，并用指针 mi 维护尚未遍历部分中字典序最小的字符。
// 遍历 s 的每个字符 c：先将其剩余频次减 1 并推进 mi，再将 c 入栈；只要栈非空且栈顶字符 <= mi，说明后续不会出现更小字符，贪心地立刻出栈写入答案。
//
// 【图示推演】
// 示例：s = 「bac」, 初始 cnt={a:1, b:1, c:1}, mi='a'
// 读 'b': cnt['b']=0, mi='a', stk=「b」, 栈顶 'b' > 'a' 不出栈
// 读 'a': cnt['a']=0 -> mi 推进为 'c', stk=「ba」
//         栈顶 'a' <= 'c' 出栈 -> ans=「a」
//         栈顶 'b' <= 'c' 出栈 -> ans=「ab」
// 读 'c': cnt['c']=0, stk=「c」, 栈顶 'c' <= 'c' 出栈 -> ans=「abc」
//
// 【复杂度分析】
// - 时间复杂度：O(n + |Σ|)，每个字符至多入栈出栈各一次，mi 最多移动 26 次，n 为 s 长度，|Σ|=26。
// - 空间复杂度：O(n + |Σ|)，辅助栈最多存储 n 个字符。
// ============================================================================

function robotWithString(s: string): string {
    const cnt = new Map<string, number>();
    for (const c of s) {
        cnt.set(c, (cnt.get(c) || 0) + 1);
    }
    const ans: string[] = [];
    const stk: string[] = [];
    let mi = 'a';
    for (const c of s) {
        cnt.set(c, (cnt.get(c) || 0) - 1);
        // 更新剩余未遍历字符中的最小字母 mi
        while (mi < 'z' && (cnt.get(mi) || 0) === 0) {
            mi = String.fromCharCode(mi.charCodeAt(0) + 1);
        }
        // 将当前字符压入栈中
        stk.push(c);
        // 只要栈顶字符 <= mi 就贪心弹出写入答案
        while (stk.length > 0 && stk[stk.length - 1] <= mi) {
            ans.push(stk.pop()!);
        }
    }
    return ans.join('');
}
