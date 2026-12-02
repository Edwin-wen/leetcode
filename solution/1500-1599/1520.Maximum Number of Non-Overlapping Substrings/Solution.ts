// ============================================================================
// 1520. 最多的不重叠子字符串 - 方法一：贪心
// 【算法思路】
// 先预处理每个字母在 s 中首次出现位置 first 与末次出现位置 last。
// 枚举每个出现过的字母作为候选起点 l = first[x]、初始右端 r = last[x]，向右扫描 [l, r]：若遇到某字符 first[y] < l 则该起点不合法直接放弃，否则将 r 扩展为 max(r, last[y])。
// 所有合法区间之间只可能相离或包含；按右端点升序排序后贪心选取互不重叠的区间，可同时保证数量最多且总长度最短。
// 【图示推演】
// 以 s = 「adefaddaccc」 为例：
//   字符区间: a:[0,7], d:[1,6], e:[2,2], f:[3,3], c:[8,10]
//   扩展后合法段: [0,7](adefadda), [2,2](e), [3,3](f), [8,10](ccc)
//   按右端点排序: [2,2], [3,3], [0,7], [8,10]
//   贪心选取: 选 [2,2](end=2) -> 选 [3,3](end=3) -> 跳过 [0,7] -> 选 [8,10] -> [「e」, 「f」, 「ccc」]。
// 【复杂度分析】
// 时间复杂度：O(n * |Σ|)，n 为字符串长度，|Σ| = 26，至多扩展 26 次区间。
// 空间复杂度：O(|Σ|)，仅需定长数组记录首尾位置及至多 26 个合法区间。
// ============================================================================

function maxNumOfSubstrings(s: string): string[] {
    const n = s.length;
    const idx = (c: string) => c.charCodeAt(0) - 97;
    const first = Array(26).fill(-1);
    const last = Array(26).fill(0);
    for (let i = 0; i < n; ++i) {
        const x = idx(s[i]);
        if (first[x] === -1) {
            // 记录每个字母首次和末次出现的下标
            first[x] = i;
        }
        last[x] = i;
    }
    const segs: number[][] = [];
    for (let x = 0; x < 26; ++x) {
        if (first[x] === -1) {
            continue;
        }
        let l = first[x],
            r = last[x];
        let i = l;
        for (; i <= r; ++i) {
            const y = idx(s[i]);
            // 若区间内字符在 l 之前出现过，则放弃该候选
            if (first[y] < l) {
                break;
            }
            // 扩展右端点以覆盖该字符的全部出现
            r = Math.max(r, last[y]);
        }
        if (i > r) {
            segs.push([l, r]);
        }
    }
    // 按右端点升序排序，贪心选取不重叠区间
    segs.sort((a, b) => a[1] - b[1]);
    const ans: string[] = [];
    let end = -1;
    for (const [l, r] of segs) {
        if (l > end) {
            ans.push(s.slice(l, r + 1));
            end = r;
        }
    }
    return ans;
}
