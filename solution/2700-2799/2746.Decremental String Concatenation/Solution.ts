// ============================================================================
// 2746. 字符串连接删减字母 - 方法一：记忆化搜索
// 【题目描述】
// 给你一个下标从 0 开始的数组 words ，它包含 n 个字符串。
//
// 定义 连接 操作 join(x, y) 表示将字符串 x 和 y 连在一起，得到 xy 。如果 x 的最后一个字符与 y 的第一个字符相等，连接后两个字符中的一个会被 删除 。
//
// 比方说 join("ab", "ba") = "aba" ， join("ab", "cde") = "abcde" 。
//
// 你需要执行 n - 1 次 连接 操作。令 str_0 = words[0] ，从 i = 1 直到 i = n - 1 ，对于第 i 个操作，你可以执行以下操作之一：
//
// - 令 str_i = join(str_i - 1, words[i])
//
// - 令 str_i = join(words[i], str_i - 1)
//
// 你的任务是使 str_n - 1 的长度 最小 。
//
// 请你返回一个整数，表示 str_n - 1 的最小长度。
//
// 示例 1：
//
// 输入：words = ["aa","ab","bc"]
// 输出：4
// 解释：这个例子中，我们按以下顺序执行连接操作，得到 str_2 的最小长度：
// str_0 = "aa"
// str_1 = join(str_0, "ab") = "aab"
// str_2 = join(str_1, "bc") = "aabc"
// str_2 的最小长度为 4 。
//
// 示例 2：
//
// 输入：words = ["ab","b"]
// 输出：2
// 解释：这个例子中，str_0 = "ab"，可以得到两个不同的 str_1：
// join(str_0, "b") = "ab" 或者 join("b", str_0) = "bab" 。
// 第一个字符串 "ab" 的长度最短，所以答案为 2 。
//
// 示例 3：
//
// 输入：words = ["aaa","c","aba"]
// 输出：6
// 解释：这个例子中，我们按以下顺序执行连接操作，得到 str_2 的最小长度：
// str_0 = "aaa"
// str_1 = join(str_0, "c") = "aaac"
// str_2 = join("aba", str_1) = "abaaac"
// str_2 的最小长度为 6 。
//
// 提示：
//
// - 1 <= words.length <= 1000
//
// - 1 <= words[i].length <= 50
//
// - words[i] 中只包含小写英文字母。
//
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
