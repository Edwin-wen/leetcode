// ============================================================================
// 2976. 转换字符串的最小成本 I - 方法一：Floyd 算法
//
// 【题目描述】
// 给你两个下标从 0 开始的字符串 source 和 target ，它们的长度均为 n 并且由 小写 英文字母组成。
//
// 另给你两个下标从 0 开始的字符数组 original 和 changed ，以及一个整数数组 cost ，其中 cost[i] 代表将字符 original[i] 更改为字符 changed[i] 的成本。
//
// 你从字符串 source 开始。在一次操作中，如果 存在 任意 下标 j 满足 cost[j] == z 、original[j] == x 以及 changed[j] == y 。你就可以选择字符串中的一个字符 x 并以 z 的成本将其更改为字符 y 。
//
// 返回将字符串 source 转换为字符串 target 所需的 最小 成本。如果不可能完成转换，则返回 -1 。
//
// 注意，可能存在下标 i 、j 使得 original[j] == original[i] 且 changed[j] == changed[i] 。
//
// 示例 1：
//
// 输入：source = "abcd", target = "acbe", original = ["a","b","c","c","e","d"], changed = ["b","c","b","e","b","e"], cost = [2,5,5,1,2,20]
// 输出：28
// 解释：将字符串 "abcd" 转换为字符串 "acbe" ：
// - 更改下标 1 处的值 'b' 为 'c' ，成本为 5 。
// - 更改下标 2 处的值 'c' 为 'e' ，成本为 1 。
// - 更改下标 2 处的值 'e' 为 'b' ，成本为 2 。
// - 更改下标 3 处的值 'd' 为 'e' ，成本为 20 。
// 产生的总成本是 5 + 1 + 2 + 20 = 28 。
// 可以证明这是可能的最小成本。
//
// 示例 2：
//
// 输入：source = "aaaa", target = "bbbb", original = ["a","c"], changed = ["c","b"], cost = [1,2]
// 输出：12
// 解释：要将字符 'a' 更改为 'b'：
// - 将字符 'a' 更改为 'c'，成本为 1
// - 将字符 'c' 更改为 'b'，成本为 2
// 产生的总成本是 1 + 2 = 3。
// 将所有 'a' 更改为 'b'，产生的总成本是 3 * 4 = 12 。
//
// 示例 3：
//
// 输入：source = "abcd", target = "abce", original = ["a"], changed = ["e"], cost = [10000]
// 输出：-1
// 解释：无法将 source 字符串转换为 target 字符串，因为下标 3 处的值无法从 'd' 更改为 'e' 。
//
// 提示：
//
// - 1 <= source.length == target.length <= 10^5
//
// - source、target 均由小写英文字母组成
//
// - 1 <= cost.length== original.length == changed.length <= 2000
//
// - original[i]、changed[i] 是小写英文字母
//
// - 1 <= cost[i] <= 10^6
//
// - original[i] != changed[i]
//
// 【算法思路】
// 将 26 个小写字母视作有向图的 26 个节点，每条转换规则 (original[i] -> changed[i], cost[i]) 为一条有向边（重边保留最小权值），自身到自身代价为 0。
// 运行 Floyd 算法在 O(26^3) 时间内求出任意两个字母之间的最小转换成本矩阵 g。
// 最后逐位遍历 source 和 target：若对应字符不同且 g[x][y] 为无穷大则返回 -1，否则累加 g[x][y]。
//
// 【图示推演】
// 以 source = 「abcd」, target = 「acbe」 为例：
//   建图并运行 Floyd 后得到最短路：g[b][c]=5, g[c][b]=g[c][e]+g[e][b]=1+2=3, g[d][e]=20
//   逐位比对：
//     i=0: a==a (0), i=1: b->c (5), i=2: c->b (3), i=3: d->e (20)
//   总最小成本 = 0 + 5 + 3 + 20 = 28
//
// 【复杂度分析】
// 时间复杂度：O(m + n + |Sigma|^3)，|Sigma| = 26，建图 O(m)，Floyd O(26^3)，扫描字符串 O(n)。
// 空间复杂度：O(|Sigma|^2)，存储 26 * 26 的最短路矩阵。
// ============================================================================

/**
 * @param {string} source
 * @param {string} target
 * @param {character[]} original
 * @param {character[]} changed
 * @param {number[]} cost
 * @return {number}
 */
var minimumCost = function (source, target, original, changed, cost) {
    const [n, m, MAX] = [source.length, original.length, Number.POSITIVE_INFINITY];
    const g = Array.from({ length: 26 }, () => Array(26).fill(MAX));
    const getIndex = ch => ch.charCodeAt(0) - 'a'.charCodeAt(0);

    for (let i = 0; i < 26; ++i) g[i][i] = 0;
    for (let i = 0; i < m; ++i) {
        const x = getIndex(original[i]);
        const y = getIndex(changed[i]);
        const z = cost[i];
        // 建有向图，重边保留最小转换成本
        g[x][y] = Math.min(g[x][y], z);
    }

    for (let k = 0; k < 26; ++k) {
        for (let i = 0; i < 26; ++i) {
            for (let j = 0; g[i][k] < MAX && j < 26; j++) {
                if (g[k][j] < MAX) {
                    // Floyd 算法求任意两字母间的最小转换成本
                    g[i][j] = Math.min(g[i][j], g[i][k] + g[k][j]);
                }
            }
        }
    }

    let ans = 0;
    for (let i = 0; i < n; ++i) {
        const x = getIndex(source[i]);
        const y = getIndex(target[i]);
        if (x === y) continue;
        // 若某字符对不可达则返回 -1，否则累加成本
        if (g[x][y] === MAX) return -1;
        ans += g[x][y];
    }
    return ans;
};
