// ============================================================================
// 1079. 活字印刷 - 方法一：频次统计 + 回溯搜索
// 【算法思路】
// 为避免相同字母产生重复排列，先统计 26 个大写字母各自的出现次数 cnt。
// 在 dfs(cnt) 中枚举所有剩余次数大于 0 的字母：选用该字母即构成一个新的非空序列（res++），将其计数减 1 后递归统计后续可扩展的序列数，回溯时恢复计数。
// 【图示推演】
// 以 tiles = 「AAB」 为例，初始 cnt = {A:2, B:1}：
//   选 A (res+1) -> 剩 {A:1, B:1}: 选 A -> 「AA」 -> 选 B -> 「AAB」; 选 B -> 「AB」 -> 选 A -> 「ABA」
//   选 B (res+1) -> 剩 {A:2, B:0}: 选 A -> 「BA」 -> 选 A -> 「BAA」
// 共统计出 8 个不同的非空序列
// 【复杂度分析】
// 时间复杂度：O(n * n!)，n 为 tiles 长度，最多枚举所有不重复排列；空间复杂度：O(n)，递归栈深度不超过 n。
// ============================================================================

function numTilePossibilities(tiles: string): number {
    const cnt: number[] = new Array(26).fill(0);
    for (const c of tiles) {
        // 统计 26 个大写字母的初始出现次数
        ++cnt[c.charCodeAt(0) - 'A'.charCodeAt(0)];
    }
    const dfs = (cnt: number[]): number => {
        let res = 0;
        for (let i = 0; i < 26; ++i) {
            // 枚举剩余次数为正的字母以自然去重
            if (cnt[i] > 0) {
                ++res;
                --cnt[i];
                // 递归统计后续序列数，回溯时恢复该字母计数
                res += dfs(cnt);
                ++cnt[i];
            }
        }
        return res;
    };
    return dfs(cnt);
}
