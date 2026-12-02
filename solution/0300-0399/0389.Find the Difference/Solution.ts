// ============================================================================
// 389. 找不同 - 方法一：字符频次计数
//
// 【算法思路】
// 字符串 t 是由 s 随机重排后额外添加一个小写字母得到的，因此 t 中恰好有一个字母的频次比 s 中多 1。
// 先统计 s 中每个小写字母的出现次数，再遍历 t 对相应字母计数减 1：
// 第一个减成负数（或遍历差值后非零）的字母即为多出来的字符。
//
// 【图示推演】
// 示例 s = 「abcd」, t = 「abcde」：
//   统计 s：a:1, b:1, c:1, d:1
//   扫描 t 扣减：a->0, b->0, c->0, d->0, e->-1 (<0) -> 返回 'e'。
//
// 【复杂度分析】
// 时间复杂度：O(n)，n 为字符串长度；空间复杂度：O(|Sigma|)，|Sigma| = 26。
// ============================================================================

function findTheDifference(s: string, t: string): string {
    const cnt: number[] = Array(26).fill(0);
    for (const c of s) {
        // 统计 s 中各字母频次，再在下一循环扣减 t 中各字母频次
        ++cnt[c.charCodeAt(0) - 'a'.charCodeAt(0)];
    }
    for (const c of t) {
        --cnt[c.charCodeAt(0) - 'a'.charCodeAt(0)];
    }
    for (let i = 0; ; ++i) {
        // 找出计数小于 0 的下标并还原为字符
        if (cnt[i] < 0) {
            return String.fromCharCode(i + 'a'.charCodeAt(0));
        }
    }
}
