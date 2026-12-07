// ============================================================================
// 3121. 统计特殊字母的数量 II - 方法一：记录首尾位置
// 【题目描述】
// 给你一个字符串 word。如果 word 中同时出现某个字母 c 的小写形式和大写形式，并且 每个 小写形式的 c 都出现在第一个大写形式的 c 之前，则称字母 c 是一个 特殊字母 。
//
// 返回 word 中 特殊字母 的数量。
//
// 示例 1:
//
// 输入：word = "aaAbcBC"
//
// 输出：3
//
// 解释：
//
// 特殊字母是 'a'、'b' 和 'c'。
//
// 示例 2:
//
// 输入：word = "abc"
//
// 输出：0
//
// 解释：
//
// word 中不存在特殊字母。
//
// 示例 3:
//
// 输入：word = "AbBCab"
//
// 输出：0
//
// 解释：
//
// word 中不存在特殊字母。
//
// 提示：
//
// - 1 <= word.length <= 2 * 10^5
//
// - word 仅由小写和大写英文字母组成。
//
// 【算法思路】
// 题目要求字母 c 的大小写均出现，且所有小写 c 都出现在第一个大写 C 之前，这等价于「最后一个小写 c 的位置 < 第一个大写 C 的位置」。
// 使用两个数组（或哈希表）first 与 last，一次遍历记录每个字符首次出现和最后一次出现的下标（1-based 以 0 表示未出现）。
// 最后枚举 26 个字母，若小写 last[a] > 0 且 last[a] < first[A]（隐含 first[A] > 0），则计数加一。
// 【图示推演】
// 示例：word = 「AbBCab」（1-based 下标 1..6）
// a: last['a']=5, first['A']=1 -> 5 < 1 不成立
// b: last['b']=6, first['B']=3 -> 6 < 3 不成立
// c: last['c']=0（未出现）-> 不成立，最终返回 0。
// 【复杂度分析】
// 时间复杂度：O(n + |Σ|)，其中 n 为字符串长度，|Σ| 为字符集大小。
// 空间复杂度：O(|Σ|)，用于存储各字符的首尾出现位置。
// ============================================================================

function numberOfSpecialChars(word: string): number {
    const first: number[] = Array.from({ length: 'z'.charCodeAt(0) + 1 }, () => 0);
    const last: number[] = Array.from({ length: 'z'.charCodeAt(0) + 1 }, () => 0);
    for (let i = 0; i < word.length; ++i) {
        const j = word.charCodeAt(i);
        // 记录字符首次出现的 1-based 位置
        if (first[j] === 0) {
            first[j] = i + 1;
        }
        // 持续更新字符最后一次出现的 1-based 位置
        last[j] = i + 1;
    }
    let ans: number = 0;
    for (let i = 0; i < 26; ++i) {
        const a = 'a'.charCodeAt(0) + i;
        const b = 'A'.charCodeAt(0) + i;
        // 判断最后一个小写位置是否严格早于第一个大写位置
        if (last[a] && last[a] < first[b]) {
            ++ans;
        }
    }
    return ans;
}
