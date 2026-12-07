// ============================================================================
// 2746. 字符串连接删减字母 - 方法一：记忆化搜索
// 【算法思路】
// 1. 每次拼接只需关心已构造字符串的首字符 a 与尾字符 b，与中间字符无关。
// 2. 定义 dfs(i, a, b) 表示从 words[i] 开始向后拼接，当前串首尾为 (a, b) 时还需增加的最小长度。
// 3. 对 words[i] 有两种接法：接在右端（若首字符等于 b 则减 1，新尾为末字符）或接在左端（若末字符等于 a 则减 1，新首为首字符），取较小值并记忆化。
// 【图示推演】
// 例: words = [「aa」, 「ab」, 「bc」]
// 初始 str0 = 「aa」(len=2, a='a', b='a')
// i=1 (「ab」): 接右 -> 「aab」(-1, 新首尾 a,b) | 接左 -> 「aba」(-1, 新首尾 a,a)
// i=2 (「bc」): 从(a,b)接右 -> 「aabc」(-1, 增1) => 总长 = 2 + 1 + 1 = 4
// 【复杂度分析】
// 时间复杂度：O(n * 26^2)；空间复杂度：O(n * 26^2)，其中 n 为单词个数。
// ============================================================================

function minimizeConcatenatedLength(words: string[]): number {
    const n = words.length;
    const f: number[][][] = Array(n)
        .fill(0)
        .map(() =>
            Array(26)
                .fill(0)
                .map(() => Array(26).fill(0)),
        );
    const dfs = (i: number, a: number, b: number): number => {
        if (i >= n) {
            return 0;
        }
        // 记忆化命中，直接返回已计算的最小增量
        if (f[i][a][b] > 0) {
            return f[i][a][b];
        }
        const s = words[i];
        const m = s.length;
        // 将 words[i] 接到右侧，若首字符与 b 相同则减 1
        const x =
            dfs(i + 1, a, s[m - 1].charCodeAt(0) - 97) - (s[0].charCodeAt(0) - 97 === b ? 1 : 0);
        // 将 words[i] 接到左侧，若尾字符与 a 相同则减 1
        const y =
            dfs(i + 1, s[0].charCodeAt(0) - 97, b) - (s[m - 1].charCodeAt(0) - 97 === a ? 1 : 0);
        // 记录并返回两种接法的最小增量
        return (f[i][a][b] = Math.min(x + m, y + m));
    };
    return (
        words[0].length +
        dfs(1, words[0][0].charCodeAt(0) - 97, words[0][words[0].length - 1].charCodeAt(0) - 97)
    );
}
