// ============================================================================
// 791. 自定义字符串排序 - 方法二：字符计数
// 【算法思路】
// 为避免排序带来的 O(n log n) 开销，先遍历 s 统计每个小写字母的出现次数，存入长度为 26 的计数数组 cnt。
// 先按 order 的顺序遍历每个字符 c，将 cnt[c] 个 c 追加到答案中，并将 cnt[c] 清零。
// 最后遍历 26 个字母，把剩余计数大于 0（即未在 order 中出现）的字符全部追加到答案末尾。
// 【图示推演】
// 以 order = 「cba」, s = 「abcd」 为例：
//   计数 cnt: a:1, b:1, c:1, d:1
//   按 order 输出: 先放 c(1个) -> 「c」，再放 b(1个) -> 「cb」，再放 a(1个) -> 「cba」
//   追加剩余字符: 放 d(1个) -> 最终返回 「cbad」。
// 【复杂度分析】
// 时间复杂度：O(m + n + |Σ|)，线性遍历 order、s 和字符集，|Σ|=26。
// 空间复杂度：O(|Σ| + n)，用于计数数组与构造结果字符串。
// ============================================================================

function customSortString(order: string, s: string): string {
    const toIndex = (c: string) => c.charCodeAt(0) - 'a'.charCodeAt(0);
    const count = new Array(26).fill(0);
    for (const c of s) {
        // 统计 s 中每个字母的频次
        count[toIndex(c)]++;
    }
    const ans: string[] = [];
    for (const c of order) {
        const i = toIndex(c);
        // 按 order 顺序重复拼接字符并清零计数
        ans.push(c.repeat(count[i]));
        count[i] = 0;
    }
    for (let i = 0; i < 26; i++) {
        if (!count[i]) continue;
        // 将剩余未在 order 中出现的字符追加到结果
        ans.push(String.fromCharCode('a'.charCodeAt(0) + i).repeat(count[i]));
    }
    return ans.join('');
}
