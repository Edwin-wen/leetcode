// ============================================================================
// 2360. 图中的最长环 - 方法一：遍历出发点
//
// 【算法思路】
// 由于每个节点至多有一条出边（内向基环树森林），从任意未访问节点出发沿唯一出边前进，最终要么走到出度为 0 的终点 (-1)，要么走到一个已访问节点 j。
// 用数组 cycle 记录本次遍历经过的节点序列：若终点 j 出现在本次 cycle 的下标 k 处，则说明发现了新环，环长为 cycle.size() - k；若 j 是之前轮次访问过的节点，则不会在 cycle 中找到，直接跳过。
//
// 【图示推演】
// 示例：edges = [3, 3, 4, 2, 3]
// 1. 从 i=0 出发：0 -> 3 -> 2 -> 4 -> (回到 3)
//    cycle = [0, 3, 2, 4]，停在已访问点 j = 3
// 2. 在 cycle 中找到 j=3 位于下标 k=1 -> 环长 = 4 - 1 = 3
// 3. 从 i=1 出发：1 -> (停在已访问点 3)，cycle=[1] 不含 3 -> 无新环，返回 3
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点仅被访问一次并在其所属 cycle 中扫描一次。
// 空间复杂度：O(n)，用于 vis 标记数组和路径列表 cycle。
// ============================================================================

impl Solution {
    pub fn longest_cycle(edges: Vec<i32>) -> i32 {
        let n = edges.len();
        let mut vis = vec![false; n];
        let mut ans = -1;

        for i in 0..n {
            if vis[i] {
                continue;
            }
            let mut j = i as i32;
            let mut cycle = Vec::new();

            // 沿出边遍历未访问节点并记录本轮路径
            while j != -1 && !vis[j as usize] {
                vis[j as usize] = true;
                cycle.push(j);
                j = edges[j as usize];
            }

            if j == -1 {
                continue;
            }

            for k in 0..cycle.len() {
                // 检查停下的节点 j 是否属于本轮路径以判定成环
                if cycle[k] == j {
                    // 更新最长环长度
                    ans = ans.max((cycle.len() - k) as i32);
                    break;
                }
            }
        }
        ans
    }
}
