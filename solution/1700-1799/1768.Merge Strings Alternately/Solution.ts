// ============================================================================
// 1768. 交替合并字符串 - 方法一：直接模拟
//
// 【算法思路】
// 从下标 0 开始同步遍历 word1 和 word2，每轮先判断 i < m 追加 word1[i]，再判断 i < n 追加 word2[i]。
// 当较短字符串遍历完毕后，循环继续把较长字符串剩余字符顺次追加到结果末尾。
//
// 【图示推演】
// 以 word1 = 「ab」, word2 = 「pqrs」 为例：
//   i=0: 取 'a', 取 'p' -> 「ap」
//   i=1: 取 'b', 取 'q' -> 「apbq」
//   i=2: word1 结束, 取 'r' -> 「apbqr」
//   i=3: word1 结束, 取 's' -> 「apbqrs」
//
// 【复杂度分析】
// 时间复杂度：O(m + n)，其中 m、n 分别为两字符串长度。
// 空间复杂度：O(1) 额外空间（不计返回结果字符串）。
// ============================================================================

function mergeAlternately(word1: string, word2: string): string {
    const ans: string[] = [];
    const [m, n] = [word1.length, word2.length];
    for (let i = 0; i < m || i < n; ++i) {
        // word1 未遍历完时追加当前字符
        if (i < m) {
            ans.push(word1[i]);
        }
        // word2 未遍历完时交替追加当前字符
        if (i < n) {
            ans.push(word2[i]);
        }
    }
    return ans.join('');
}
