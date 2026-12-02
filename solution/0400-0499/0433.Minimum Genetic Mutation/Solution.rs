// ============================================================================
// 433. 最小基因变化 - 方法一：广度优先搜索（BFS）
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
// ============================================================================

use std::collections::{HashSet, VecDeque};

impl Solution {
    pub fn min_mutation(start_gene: String, end_gene: String, bank: Vec<String>) -> i32 {
        let mut q = VecDeque::new();
        q.push_back((start_gene.clone(), 0));
        let mut vis = HashSet::new();
        vis.insert(start_gene);

        while let Some((gene, depth)) = q.pop_front() {
            // 达到目标基因序列时直接返回当前变化步数
            if gene == end_gene {
                return depth;
            }
            for next in &bank {
                // 统计两基因序列差异字符数，超过 1 处则提前中断比较
                let mut c = 2;
                for k in 0..8 {
                    if gene.as_bytes()[k] != next.as_bytes()[k] {
                        c -= 1;
                    }
                    if c == 0 {
                        break;
                    }
                }
                // 差异恰好 1 位且未访问过时标记并入队
                if c > 0 && !vis.contains(next) {
                    vis.insert(next.clone());
                    q.push_back((next.clone(), depth + 1));
                }
            }
        }
        -1
    }
}
