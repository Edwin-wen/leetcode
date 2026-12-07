// ============================================================================
// 433. 最小基因变化 - 方法一：广度优先搜索（BFS）
//
// 【题目描述】
// 基因序列可以表示为一条由 8 个字符组成的字符串，其中每个字符都是 'A'、'C'、'G' 和 'T' 之一。
//
// 假设我们需要调查从基因序列 start 变为 end 所发生的基因变化。一次基因变化就意味着这个基因序列中的一个字符发生了变化。
//
// - 例如，"AACCGGTT" --> "AACCGGTA" 就是一次基因变化。
//
// 另有一个基因库 bank 记录了所有有效的基因变化，只有基因库中的基因才是有效的基因序列。（变化后的基因必须位于基因库 bank 中）
//
// 给你两个基因序列 start 和 end ，以及一个基因库 bank ，请你找出并返回能够使 start 变化为 end 所需的最少变化次数。如果无法完成此基因变化，返回 -1 。
//
// 注意：起始基因序列 start 默认是有效的，但是它并不一定会出现在基因库中。
//
// 示例 1：
//
// 输入：start = "AACCGGTT", end = "AACCGGTA", bank = ["AACCGGTA"]
// 输出：1
//
// 示例 2：
//
// 输入：start = "AACCGGTT", end = "AAACGGTA", bank = ["AACCGGTA","AACCGCTA","AAACGGTA"]
// 输出：2
//
// 示例 3：
//
// 输入：start = "AAAAACCC", end = "AACCCCCC", bank = ["AAAACCCC","AAACCCCC","AACCCCCC"]
// 输出：3
//
// 提示：
//
// - start.length == 8
//
// - end.length == 8
//
// - 0 <= bank.length <= 10
//
// - bank[i].length == 8
//
// - start、end 和 bank[i] 仅由字符 ['A', 'C', 'G', 'T'] 组成
//
// 【算法思路】
// 将每个合法的 8 位基因序列视为图中的一个节点，若两个基因序列恰好有 1 个字符不同，则在它们之间连一条边。
// 求从 startGene 到 endGene 的最少变化次数，等价于在无权图中求最短路径，因此使用广度优先搜索（BFS）。
// 从 startGene 出发按步数逐层扩展，每次在基因库 bank 中寻找尚未访问且与当前基因恰好相差 1 个字符的序列加入队列并标记已访问，首次到达 endGene 时的搜索深度即为最小变化次数。
//
// 【图示推演】
// 以 start=「AACCGGTT」, end=「AAACGGTA」, bank=[「AACCGGTA」,「AACCGCTA」,「AAACGGTA」]：
//   深度 0: 「AACCGGTT」
//   深度 1: 匹配差 1 位的「AACCGGTA」（改第 8 位 T->A）
//   深度 2: 匹配差 1 位的「AAACGGTA」（改第 3 位 C->A） == endGene -> 返回 2
//
// 【复杂度分析】
// 时间复杂度：O(L * m^2) 或按字符替换视作 O(C * L * m)，其中 L = 8 为基因长度，m 为 bank 大小。
// 空间复杂度：O(L * m)，队列与已访问集合 vis 最多存储 bank 中全部序列。
//
// 【语言实现说明】
// TS 版本利用数组迭代器的动态特性，在 for-of 遍历数组队列 q 的过程中直接 push 新节点实现 BFS。
// ============================================================================

function minMutation(startGene: string, endGene: string, bank: string[]): number {
    const q: [string, number][] = [[startGene, 0]];
    const vis = new Set<string>([startGene]);
    for (const [gene, depth] of q) {
        // 首次抵达目标基因立即返回当前步数
        if (gene === endGene) {
            return depth;
        }
        for (const next of bank) {
            // 统计两基因差异数，差异超过 1 时提前停止内层比较
            let c = 2;
            for (let k = 0; k < 8 && c > 0; ++k) {
                if (gene[k] !== next[k]) {
                    --c;
                }
            }
            // 满足单字符突变且未访问过时入队并记录到 Set
            if (c && !vis.has(next)) {
                q.push([next, depth + 1]);
                vis.add(next);
            }
        }
    }
    return -1;
}
