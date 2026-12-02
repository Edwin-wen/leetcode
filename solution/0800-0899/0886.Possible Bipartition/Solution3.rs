// ============================================================================
// 886. 可能的二分法 - 方法三：显式栈迭代染色
//
// 【算法思路】
// 核心二分图染色逻辑与方法一完全一致，但使用显式栈（迭代 DFS）替代递归调用，避免当嫌恶关系形成长链时触发递归深度上限（如 Python 默认递归栈限制）。
// 遍历所有节点，遇到未染色节点 start 则染为 1 并入栈；每次弹出节点 i，检查其所有邻居 j：若与 i 同色则返回 false，若未染色则染为 3 - color[i] 并压栈。
//
// 【图示推演】
// 示例：n = 4, dislikes = [[1, 2], [1, 3], [2, 4]]（转为 0-based）
// start=0: color[0]=1, stk=[0]
// 弹 0: 邻居 1, 2 染 2, stk=[1, 2]
// 弹 2: 邻居 0(色1!=2), stk=[1]
// 弹 1: 邻居 0(色1!=2), 邻居 3 染 1, stk=[3]
// 弹 3: 邻居 1(色2!=1), 栈空 -> 无冲突返回 true
//
// 【复杂度分析】
// - 时间复杂度：O(n + m)，每个节点与每条边均访问常数次。
// - 空间复杂度：O(n + m)，邻接表、颜色数组与显式栈空间。
// ============================================================================

impl Solution {
    pub fn possible_bipartition(n: i32, dislikes: Vec<Vec<i32>>) -> bool {
        let n = n as usize;
        let mut g = vec![Vec::new(); n];
        for d in dislikes.iter() {
            let a = d[0] as usize - 1;
            let b = d[1] as usize - 1;
            g[a].push(b);
            g[b].push(a);
        }
        let mut color = vec![0; n];
        for start in 0..n {
            if color[start] != 0 {
                continue;
            }
            color[start] = 1;
            // 使用 Vec 作为显式栈进行迭代二分图染色
            let mut stk = vec![start];
            while let Some(i) = stk.pop() {
                for &j in &g[i] {
                    // 邻居与当前节点同色则无法二分
                    if color[j] == color[i] {
                        return false;
                    }
                    if color[j] == 0 {
                        // 未染色邻居染相反颜色并入栈
                        color[j] = 3 - color[i];
                        stk.push(j);
                    }
                }
            }
        }
        true
    }
}
